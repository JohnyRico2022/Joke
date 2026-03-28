package ru.nikita.jokesapp.utils

import android.content.Context
import java.util.UUID


object UserIdManager {
    private const val PREF_NAME = "PREF_NAME"
    private const val KEY_USER_ID = "KEY_USER_ID"


    fun getUserId(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        var userId = prefs.getString(KEY_USER_ID, null)

        if (userId == null) {
            userId = UUID.randomUUID().toString()
            prefs.edit().putString(KEY_USER_ID, userId).apply()
        }
        return userId
    }

    fun resetUserId(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY_USER_ID).apply()
    }

}