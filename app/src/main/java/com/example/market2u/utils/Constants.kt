package com.example.market2u.utils

object Constants {
    // IMPORTANT: Change this IP to your computer's IP address if this one doesn't work.
    // Try "ipconfig" in terminal to find your IPv4 address.
    // Common IPs: 192.168.1.X, 10.0.0.X, or 192.168.137.1 (Hotspot)
    const val BASE_URL = "http://192.168.137.1:8080/api/"
    const val SHARED_PREF_NAME = "market2u_pref"
    const val KEY_USER_TOKEN = "user_token"
    const val KEY_USER_ID = "user_id"
    const val KEY_USER_EMAIL = "user_email"
    const val KEY_USER_NAME = "user_name"
    const val KEY_USER_ROLE = "user_role"
    const val KEY_IS_LOGGED_IN = "is_logged_in"
}
