package com.devom.models.payment

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WithdrawResponse(
    @SerialName("remaining_balance") val remainingBalance: Int,
)