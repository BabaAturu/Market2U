package com.example.market2u.utils

import android.text.TextUtils
import android.util.Patterns

object Validator {
    fun isValidEmail(email: String?): Boolean {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email!!).matches()
    }

    fun isValidPassword(password: String?): Boolean {
        return !TextUtils.isEmpty(password) && password!!.length >= 6
    }

    fun isNotEmpty(text: String?): Boolean {
        return !TextUtils.isEmpty(text)
    }
}
