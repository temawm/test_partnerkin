package com.partnerkin.test.core.data.mappers

import com.partnerkin.test.core.data.dto.ConferenceCategoryDto
import com.partnerkin.test.core.data.dto.ConferenceDetailDataDto
import com.partnerkin.test.core.data.dto.ConferenceImageDto
import com.partnerkin.test.core.data.dto.ConferenceTypeDto
import com.partnerkin.test.core.domain.models.ConferenceCategory
import com.partnerkin.test.core.domain.models.ConferenceDetail
import com.partnerkin.test.core.domain.models.ConferenceImage
import com.partnerkin.test.core.domain.models.ConferenceType

fun ConferenceDetailDataDto.toDomain(): ConferenceDetail {
    return ConferenceDetail(
        id = id,
        name = name,
        format = format,
        status = status,
        statusTitle = statusTitle,
        url = url,
        image = image.toDomain(),
        rating = rating,
        startDate = startDate,
        endDate = endDate,
        isOneDay = oneday == 1,
        customDate = customDate,
        countryId = countryId,
        country = country,
        cityId = cityId,
        city = city,
        categories = categories.map { it.toDomain() },
        typeId = typeId,
        type = type.toDomain(),
        registerUrl = registerUrl,
        about = about
    )
}

fun ConferenceImageDto.toDomain(): ConferenceImage {
    return ConferenceImage(
        id = id,
        url = url,
        preview = preview,
        placeholderColor = placeholderColor,
        width = width,
        height = height
    )
}

fun ConferenceCategoryDto.toDomain(): ConferenceCategory {
    return ConferenceCategory(
        id = id,
        name = name,
        url = url
    )
}

fun ConferenceTypeDto.toDomain(): ConferenceType {
    return ConferenceType(
        id = id,
        name = name
    )
}