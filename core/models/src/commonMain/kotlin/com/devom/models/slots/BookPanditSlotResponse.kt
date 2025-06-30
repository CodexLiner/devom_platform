package com.devom.models.slots

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookPanditSlotResponse(
    @SerialName("booking_id") val bookingId: String,
)