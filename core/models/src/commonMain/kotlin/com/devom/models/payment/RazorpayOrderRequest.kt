package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RazorpayOrderRequest(
    val amount: Int,
    val currency: String,
    val receipt: String,
    val notes: Map<String, String>? = null,
    val customField: String? = null
)
