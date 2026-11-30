package com.example.studying.domain

interface AppDetailsRepository {
    suspend fun get(id: String): AppDetails
}