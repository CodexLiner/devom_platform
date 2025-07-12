package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RazorpayOrderResponse(
    val id: String,
    val entity: String,
    val amount: Int,
    
    @SerialName("amount_paid")
    val amountPaid: Int,
    
    @SerialName("amount_due")
    val amountDue: Int,

    val currency: String,
    val receipt: String,
    val status: String,
    val attempts: Int,

    @SerialName("created_at")
    val createdAt: Long,

    @SerialName("offer_id")
    val offerId: String? = null,

    val notes: Map<String, String>? = null
)
