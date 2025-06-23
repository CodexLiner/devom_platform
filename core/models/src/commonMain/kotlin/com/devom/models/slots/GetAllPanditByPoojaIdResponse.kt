package com.devom.models.slots
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAllPanditByPoojaIdResponse(
    @SerialName("user_id") val userId: Int = 0,

    @SerialName("fullname") val fullName: String = "",

    @SerialName("verified") val verified: String = "",

    @SerialName("city") val city: String = "",

    @SerialName("state") val state: String = "",

    @SerialName("country") val country: String = "",

    @SerialName("profile_picture_url") val profilePictureUrl: String = "",

    @SerialName("qualifications") val qualifications: String = "",

    @SerialName("specialty") val specialty: String = "",

    @SerialName("languages") val languages: String = "",

    @SerialName("with_item_price") val withItemPrice: String = "",

    @SerialName("without_item_price") val withoutItemPrice: String = "",

    @SerialName("experience_years") val experienceYears: Int = 0,

    @SerialName("services_offered") val servicesOffered: String = "",

    @SerialName("total_reviews") val totalReviews: Int = 0,

    @SerialName("average_rating") val averageRating: String = "",

    @SerialName("video_urls") val videoUrls: List<String> = emptyList(),

    @SerialName("certificate_urls") val certificateUrls: String = "",

    @SerialName("reviews") val reviews: List<String> = emptyList(),

    @SerialName("photo_urls") val photoUrls: List<String> = emptyList(),
)