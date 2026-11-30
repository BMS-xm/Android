package com.example.studying.data

import com.example.studying.R
import com.example.studying.domain.AppDetails

class AppDetailsMapper {
    fun map(dto: AppDetailsDto): AppDetails {
        return AppDetails(
            iconUrl = dto.iconUrl.replaceFirst("https", "http"),
            title = dto.name,
            developer = dto.developer,
            description = dto.description,
            category = dto.category
        )
    }
}