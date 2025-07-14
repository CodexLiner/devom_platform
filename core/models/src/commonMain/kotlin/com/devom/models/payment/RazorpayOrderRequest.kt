package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RazorpayOrderRequest(
    val amount: Int,
    val currency: String,
    val receipt: String,
    val notes: Notes,
    val customField: String? = null
)

@Serializable
data class Notes(
    val customer_name: String,
    val user_id: String,
    val event: String
)