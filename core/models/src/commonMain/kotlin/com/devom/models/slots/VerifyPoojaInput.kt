package com.devom.models.slots

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VerifyPoojaInput(
    @SerialName("otp") val otp: String,
    @SerialName("booking_id") val bookingId: String,
    @SerialName("type") val type: String,
)