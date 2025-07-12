package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VerifyTransactionRequest(
    @SerialName("razorpay_order_id")
    val razorpayOrderId: String,

    @SerialName("razorpay_payment_id")
    val razorpayPaymentId: String,

    @SerialName("razorpay_signature")
    val razorpaySignature: String
)

@Serializable
data class VerifyTransactionResponse(
    val id: String,
    val entity: String,
    val amount: Int,
    val amount_paid: Int,
    val amount_due: Int,
    val currency: String,
    val receipt: String,
    val status: String,
    val attempts: Int,
    val created_at: Int
)