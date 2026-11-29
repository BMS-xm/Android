package com.example.studying.data

import com.example.studying.domain.AppDetails
import com.example.studying.domain.AppDetailsRepository

class AppDetailsRepositoryImpl(
    private val api: AppDetailsApi,
    private val mapper: AppDetailsMapper
) : AppDetailsRepository{
    override suspend fun get(id: String): AppDetails{
        val dto = api.get(id)
        val domain = mapper.map(dto)
        return domain
    }
}