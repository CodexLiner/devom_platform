package com.devom.network

import com.devom.models.auth.UserRequestResponse
import com.devom.network.TokenManager.settings
import com.russhwolf.settings.get


fun getUser() : UserRequestResponse {
    val userString = settings.get<String>(USER).orEmpty()
    val user =  NetworkClient.config.jsonConfig.decodeFromString<UserRequestResponse>(userString)
    if (user.userId == 0) {
        NetworkClient.onLogout("User Session has been Expired")
    }
    return user
}