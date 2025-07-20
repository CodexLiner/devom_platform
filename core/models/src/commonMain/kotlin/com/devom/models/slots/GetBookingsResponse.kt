package com.devom.models.slots

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetBookingsResponse(
    @SerialName("booking_id") val bookingId: Int = 0,
    @SerialName("booking_code") val bookingCode: String = "",
    @SerialName("status") val status: String = "",
    @SerialName("booking_date") val bookingDate: String = "",
    @SerialName("item_ids") val bookingItems: List<BookingItem> = listOf(),
    @SerialName("user_name") val userName: String = "",
    @SerialName("address") val address: String = "",
    @SerialName("mobile_no") val mobileNo: String = "",
    @SerialName("city") val city: String = "",
    @SerialName("state") val state: String = "",
    @SerialName("country") val country: String = "",
    @SerialName("pooja_name") val poojaName: String = "",
    @SerialName("pooja_id") val poojaId: String = "",
    @SerialName("pandit_name") val panditName: String = "",
    @SerialName("user_imagge") val userImage: String? = null,
    @SerialName("pooja_image") val poojaImage: String? = null,
    @SerialName("available_date") val availableDate: String = "",
    @SerialName("pandit_id") val panditId: String = "",
    @SerialName("start_pin") val startPin: String = "",
    @SerialName("end_pin") val endPin: String = "",
    @SerialName("start_time") val startTime: String = "",
    @SerialName("end_time") val endTime: String = "",
    @SerialName("is_wtih_item") val isWithItem : Int = 0,
    @SerialName("payment_mode") val isPaid : Int = 0,
    @SerialName("is_urgent") val isUrgent : Int = 0,
    @SerialName("total_amount") val totalAmount : Float = 0f,
)

@Serializable
data class BookingItem(
    val name: String = "",
    val description: String = "",
    val id : Int = 0,
//    var image: String = "",
)
