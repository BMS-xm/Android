package com.example.studying.data

import com.example.studying.domain.App
import com.example.studying.domain.AppListRepository

class AppListRepositoryImpl(
    private val api: AppApi,
    private val mapper: AppMapper
) : AppListRepository{
    override suspend fun get(): List<App>{
        val dtoList = api.getAppList()
        val domainList = dtoList.map { mapper.map(it) }
        return domainList
    }
}