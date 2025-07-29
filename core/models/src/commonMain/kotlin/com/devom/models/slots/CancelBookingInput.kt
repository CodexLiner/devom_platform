package com.devom.models.slots

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CancelBookingInput(
    @SerialName("name") val name: String,
    @SerialName("booking_id") val bookingId: String,
    @SerialName("slug") val reason: String,
    @SerialName("descripton") val description: String,
)