package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WithdrawInput (
    @SerialName("user_id") val userId: Int,
    @SerialName("amount") val amount: Int
)