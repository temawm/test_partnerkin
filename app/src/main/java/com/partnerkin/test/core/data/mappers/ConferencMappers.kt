package com.partnerkin.test.core.data.mappers

import com.partnerkin.test.core.data.dto.CategoryDto
import com.partnerkin.test.core.data.dto.ConferenceDto
import com.partnerkin.test.core.data.dto.ImageDto
import com.partnerkin.test.core.data.dto.TypeDto
import com.partnerkin.test.core.domain.models.Category
import com.partnerkin.test.core.domain.models.Conference
import com.partnerkin.test.core.domain.models.Image
import com.partnerkin.test.core.domain.models.Type

fun ConferenceDto.toDomain(): Conference {
    return Conference(
        id = id,
        title = name,
        format = format,
        status = status,
        statusTitle = statusTitle,
        url = url,
        image = image?.toDomain(),
        rating = rating,
        startDate = startDate,
        endDate = endDate,
        isOneDay = oneday == 1,
        country = country,
        city = city,
        categories = categories.map { it.toDomain() },
        type = type?.toDomain()
    )
}

fun ImageDto.toDomain() = Image(
    id = id,
    url = url,
    preview = preview,
    width = width,
    height = height
)

fun CategoryDto.toDomain() = Category(
    id = id,
    name = name,
    url = url
)

fun TypeDto.toDomain() = Type(
    id = id,
    name = name
)
