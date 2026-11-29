package com.example.studying.data

import com.example.studying.R
import com.example.studying.domain.App

class AppMapper {
    fun map(dto: AppDto): App {
        return App(
            id = dto.id,
            iconUrl = dto.iconUrl.replaceFirst("https", "http"),
            title = dto.name,
            description = dto.description,
            category = dto.category
        )
    }
}