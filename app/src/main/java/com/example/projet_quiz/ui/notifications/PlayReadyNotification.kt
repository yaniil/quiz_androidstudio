package com.example.projet_quiz.ui.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.projet_quiz.MainActivity
import com.example.projet_quiz.R
import com.example.projet_quiz.data.settings.ModeManager
import java.util.concurrent.TimeUnit

private const val CHANNEL_ID = "quiz_ready_channel"
private const val NOTIFICATION_ID = 1001

object PlayReadyNotification {

    fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Jeu disponible"
            val desc = "Notification lorsque vous pouvez rejouer en mode gratuit"
            val channel = NotificationChannel(
                CHANNEL_ID,
                name,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = desc
            }

            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    /** Affiche immédiatement la notification */
    fun showPlayReadyNotification(context: Context) {
        createChannel(context)

        // Permission Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            if (!granted) return
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("GeoMaster Quiz")
            .setContentText("Tu peux rejouer en mode gratuit 🎮")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, builder.build())
    }

    /** Programme la notif pour quand le cooldown sera terminé */
    fun schedulePlayReadyNotification(context: Context) {
        if (ModeManager.isPremium(context)) return

        val delayMs = ModeManager.millisUntilNextPlay(context)

        if (delayMs <= 0L) {
            showPlayReadyNotification(context)
            return
        }

        val workRequest = OneTimeWorkRequestBuilder<PlayReadyWorker>()
            .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
            .addTag(PlayReadyWorker.WORK_NAME)
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            PlayReadyWorker.WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }
}
