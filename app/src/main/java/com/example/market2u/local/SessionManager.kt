package com.example.market2u.local

import com.example.market2u.model.User
import com.example.market2u.utils.Constants

class SessionManager(context: android.content.Context) {
    private val sharedPrefManager: SharedPrefManager = SharedPrefManager.getInstance(context)

    fun saveUserSession(user: User) {
        sharedPrefManager.saveInt(Constants.KEY_USER_ID, user.id)
        sharedPrefManager.saveString(Constants.KEY_USER_NAME, user.name)
        sharedPrefManager.saveString(Constants.KEY_USER_EMAIL, user.email)
        sharedPrefManager.saveString(Constants.KEY_USER_ROLE, user.role)
        user.token?.let {
            sharedPrefManager.saveString(Constants.KEY_USER_TOKEN, it)
        }
        sharedPrefManager.saveBoolean(Constants.KEY_IS_LOGGED_IN, true)
    }

    val isLoggedIn: Boolean
        get() = sharedPrefManager.getBoolean(Constants.KEY_IS_LOGGED_IN)

    val token: String?
        get() = sharedPrefManager.getString(Constants.KEY_USER_TOKEN)

    val user: User
        get() {
            val id = sharedPrefManager.getInt(Constants.KEY_USER_ID)
            val name = sharedPrefManager.getString(Constants.KEY_USER_NAME)
            val email = sharedPrefManager.getString(Constants.KEY_USER_EMAIL)
            val role = sharedPrefManager.getString(Constants.KEY_USER_ROLE)
            val user = User(id, name, email, null)
            user.role = role
            return user
        }

    fun logout() {
        sharedPrefManager.clear()
    }
}
