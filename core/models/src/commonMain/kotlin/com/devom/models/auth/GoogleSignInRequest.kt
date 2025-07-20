package com.devom.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class GoogleSignInRequest(
    val token: String = "",
    val email: String = "",
    val name: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val photoUrl: String = "",
    val isPandit : Boolean = false
)