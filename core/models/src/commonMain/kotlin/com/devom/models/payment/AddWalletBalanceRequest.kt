package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddWalletBalanceRequest(
    @SerialName("user_id") val walletId: String,
    val amount: Double,
    val type: String,
)