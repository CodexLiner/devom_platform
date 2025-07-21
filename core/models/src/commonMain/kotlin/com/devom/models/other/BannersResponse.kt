package com.devom.models.other

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BannersResponse(
    @SerialName("id") val id: Int = 0,

    @SerialName("title") val title: String = "",

    @SerialName("image_url") val imageUrl: String = "",

    @SerialName("button_text") val buttonText: String = "",

    @SerialName("redirect_type") val redirectType: String = "",

    @SerialName("redirect_value") val redirectValue: String = "",

    @SerialName("status") val status: String = "",

    @SerialName("created_at") val createdAt: String = "",

    @SerialName("updated_at") val updatedAt: String = "",
    @SerialName("banner_type") val bannerType: String = "",
)
