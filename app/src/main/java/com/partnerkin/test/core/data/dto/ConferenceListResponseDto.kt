package com.partnerkin.test.core.data.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ConferenceListResponseDto(
    @SerialName("error") val error: String? = null,
    @SerialName("data") val data: ConferenceDataDto
)

@Serializable
data class ConferenceDataDto(
    @SerialName("counts") val counts: Int,
    @SerialName("pagination") val pagination: PaginationDto,
    @SerialName("result") val result: List<ConferenceWrapperDto>
)

@Serializable
data class PaginationDto(
    @SerialName("page_size") val pageSize: Int,
    @SerialName("current_page") val currentPage: Int
)

@Serializable
data class ConferenceWrapperDto(
    @SerialName("view_type") val viewType: Int,
    @SerialName("conference") val conference: ConferenceDto
)

@Serializable
data class ConferenceDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("format") val format: String,
    @SerialName("status") val status: String,
    @SerialName("status_title") val statusTitle: String,
    @SerialName("url") val url: String,
    @SerialName("image") val image: ImageDto?,
    @SerialName("rating") val rating: Double? = null,
    @SerialName("start_date") val startDate: String?,
    @SerialName("end_date") val endDate: String?,
    @SerialName("oneday") val oneday: Int?,
    @SerialName("custom_date") val customDate: String? = null,
    @SerialName("country_id") val countryId: Int?,
    @SerialName("country") val country: String?,
    @SerialName("city_id") val cityId: Int?,
    @SerialName("city") val city: String?,
    @SerialName("categories") val categories: List<CategoryDto> = emptyList(),
    @SerialName("type_id") val typeId: Int?,
    @SerialName("type") val type: TypeDto?
)

@Serializable
data class ImageDto(
    @SerialName("id") val id: String,
    @SerialName("url") val url: String,
    @SerialName("preview") val preview: String?,
    @SerialName("placeholder_color") val placeholderColor: String? = null,
    @SerialName("width") val width: Int?,
    @SerialName("height") val height: Int?
)

@Serializable
data class CategoryDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("url") val url: String
)

@Serializable
data class TypeDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String
)
