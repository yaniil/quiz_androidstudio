package com.example.projet_quiz.data.settings

import android.content.Context

object ModeManager {

    private const val PREFS_NAME = "quiz_prefs"
    private const val KEY_IS_PREMIUM = "is_premium"
    private const val KEY_LAST_PLAY = "last_play"


    private const val FREE_COOLDOWN_MINUTES = 1L

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Mode premium

    fun isPremium(context: Context): Boolean =
        prefs(context).getBoolean(KEY_IS_PREMIUM, false)

    fun setPremium(context: Context, value: Boolean) {
        prefs(context).edit()
            .putBoolean(KEY_IS_PREMIUM, value)
            .apply()
    }

    // Cooldown gratuit

    fun setLastPlayNow(context: Context) {
        prefs(context).edit()
            .putLong(KEY_LAST_PLAY, System.currentTimeMillis())
            .apply()
    }

    fun getLastPlayTimestamp(context: Context): Long =
        prefs(context).getLong(KEY_LAST_PLAY, 0L)

    private fun cooldownMillis(): Long = FREE_COOLDOWN_MINUTES * 60_000L

    fun canPlayNow(context: Context): Boolean {
        // Premium = toujours autorisé
        if (isPremium(context)) return true

        val last = getLastPlayTimestamp(context)
        if (last == 0L) return true // jamais joué

        val elapsed = System.currentTimeMillis() - last
        return elapsed >= cooldownMillis()
    }

    fun millisUntilNextPlay(context: Context): Long {
        if (isPremium(context)) return 0L

        val last = getLastPlayTimestamp(context)
        if (last == 0L) return 0L

        val remaining = cooldownMillis() - (System.currentTimeMillis() - last)
        return remaining.coerceAtLeast(0L)
    }

    fun minutesUntilNextPlay(context: Context): Long {
        val millis = millisUntilNextPlay(context)
        return millis / 60_000L
    }

    // Temps restant en secondes (pour l’affichage < 1 min)
    fun secondsUntilNextPlay(context: Context): Long {
        val millis = millisUntilNextPlay(context)
        return millis / 1000L
    }
}
