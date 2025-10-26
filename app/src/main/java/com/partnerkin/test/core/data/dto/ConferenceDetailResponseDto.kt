package com.partnerkin.test.core.data.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ConferenceDetailResponseDto(
    val error: String? = null,
    val data: ConferenceDetailDataDto
)

@Serializable
data class ConferenceDetailDataDto(
    val id: Int,
    val name: String,
    val format: String,
    val status: String,
    @SerialName("status_title")
    val statusTitle: String,
    val url: String,
    val image: ConferenceImageDto,
    val rating: Double? = null,
    @SerialName("start_date")
    val startDate: String,
    @SerialName("end_date")
    val endDate: String,
    val oneday: Int,
    @SerialName("custom_date")
    val customDate: String? = null,
    @SerialName("country_id")
    val countryId: Int,
    val country: String,
    @SerialName("city_id")
    val cityId: Int,
    val city: String,
    val categories: List<ConferenceCategoryDto>,
    @SerialName("type_id")
    val typeId: Int,
    val type: ConferenceTypeDto,
    @SerialName("register_url")
    val registerUrl: String,
    val about: String
)

@Serializable
data class ConferenceImageDto(
    val id: String,
    val url: String,
    val preview: String,
    @SerialName("placeholder_color")
    val placeholderColor: String? = null,
    val width: Int,
    val height: Int
)

@Serializable
data class ConferenceCategoryDto(
    val id: Int,
    val name: String,
    val url: String
)

@Serializable
data class ConferenceTypeDto(
    val id: Int,
    val name: String
)