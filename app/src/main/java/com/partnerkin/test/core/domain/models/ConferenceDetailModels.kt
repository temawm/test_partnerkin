package com.partnerkin.test.core.domain.models

data class ConferenceDetail(
    val id: Int,
    val name: String,
    val format: String,
    val status: String,
    val statusTitle: String,
    val url: String,
    val image: ConferenceImage,
    val rating: Double?,
    val startDate: String,
    val endDate: String,
    val isOneDay: Boolean,
    val customDate: String?,
    val countryId: Int,
    val country: String,
    val cityId: Int,
    val city: String,
    val categories: List<ConferenceCategory>,
    val typeId: Int,
    val type: ConferenceType,
    val registerUrl: String,
    val about: String,
    val keyFeatures: List<String> = emptyList(),
    val targetAudience: List<String> = emptyList()
)

data class ConferenceImage(
    val id: String,
    val url: String,
    val preview: String,
    val placeholderColor: String?,
    val width: Int,
    val height: Int
)

data class ConferenceCategory(
    val id: Int,
    val name: String,
    val url: String
)

data class ConferenceType(
    val id: Int,
    val name: String
)