package com.devom.models.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SaveUserDeviceTokenRequest(
    @SerialName("device_type") val deviceType: String,
    @SerialName("device_token") val deviceToken: String,
)