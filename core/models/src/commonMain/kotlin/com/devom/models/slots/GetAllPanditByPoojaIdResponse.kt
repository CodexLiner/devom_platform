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

    @SerialName("video_urls") val videoUrls: List<VideoUrl> = emptyList(),

    @SerialName("certificate_urls") val certificateUrls: String = "",

    @SerialName("reviews") val reviews: List<Review> = emptyList(),

    @SerialName("photo_urls") val photoUrls: List<String> = emptyList(),
    @SerialName("about_us") val aboutUs: String = "",
)

@Serializable
data class VideoUrl(val  url: String = "")


@Serializable
data class Review(
    @SerialName("pandit_id")
    val panditId: Int = 0,

    @SerialName("rating")
    val rating: String = "",

    @SerialName("review_text")
    val reviewText: String = "",

    @SerialName("created_at")
    val createdAt: String = "",

    @SerialName("reviewer_name")
    val reviewerName: String = "",

    @SerialName("reviewer_image")
    val reviewerImage: String = ""
)