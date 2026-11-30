package com.example.vk_course.domain.repository

import com.example.vk_course.domain.model.Application
import kotlinx.coroutines.flow.Flow

interface ApplicationRepository {
    fun getAllApplications(): Flow<List<Application>>
    fun observeAppDetailsFromDB(id: String): Flow<Application?>
    suspend fun toggleWishlist(app: Application)
    suspend fun refreshAppDetails(id: String)
}