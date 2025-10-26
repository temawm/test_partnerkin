package com.partnerkin.test.core.domain.models

data class Conference(
    val id: Int,
    val title: String,
    val format: String,
    val status: String,
    val statusTitle: String,
    val url: String,
    val image: Image?,
    val rating: Double?,
    val startDate: String?,
    val endDate: String?,
    val isOneDay: Boolean,
    val country: String?,
    val city: String?,
    val categories: List<Category>?,
    val type: Type?
)

data class Category(
    val id: Int,
    val name: String,
    val url: String
)

data class Image(
    val id: String,
    val url: String,
    val preview: String?,
    val width: Int?,
    val height: Int?
)

data class Type(
    val id: Int,
    val name: String
)
