package com.example.dating_website.presentation.session

import android.content.Context

object UserSession {
    private const val PREFS = "user_prefs"
    private const val KEY_USER_ID = "user_id"

    private fun prefs(ctx: Context) =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun saveUserId(ctx: Context, userId: Int) {
        prefs(ctx).edit().putInt(KEY_USER_ID, userId).apply()
    }

    fun getUserId(ctx: Context): Int? {
        val id = prefs(ctx).getInt(KEY_USER_ID, -1)
        return if (id == -1) null else id
    }

    fun isLoggedIn(ctx: Context): Boolean = getUserId(ctx) != null

    fun logout(ctx: Context) {
        prefs(ctx).edit().remove(KEY_USER_ID).apply()
    }
}