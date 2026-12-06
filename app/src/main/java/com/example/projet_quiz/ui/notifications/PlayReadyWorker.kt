package com.example.projet_quiz.ui.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.ExistingWorkPolicy
import com.example.projet_quiz.data.settings.ModeManager
import java.util.concurrent.TimeUnit

class PlayReadyWorker(
    private val appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {

        // PREMIUM → jamais de blocage
        if (ModeManager.isPremium(appContext)) {
            return Result.success()
        }

        // Cooldown terminé → afficher notif
        if (ModeManager.canPlayNow(appContext)) {
            PlayReadyNotification.showPlayReadyNotification(appContext)
            return Result.success()
        }

        // Sinon → reprogrammer le Worker
        val delayMs = ModeManager.millisUntilNextPlay(appContext)

        if (delayMs > 0) {
            val request = OneTimeWorkRequestBuilder<PlayReadyWorker>()
                .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
                .addTag(WORK_NAME)
                .build()

            WorkManager.getInstance(appContext)
                .enqueueUniqueWork(WORK_NAME, ExistingWorkPolicy.REPLACE, request)
        }

        return Result.success()
    }

    companion object {
        const val WORK_NAME = "play_ready_worker"
    }
}
