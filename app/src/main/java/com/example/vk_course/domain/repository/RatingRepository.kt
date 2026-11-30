package com.example.vk_course.domain.repository

interface RatingRepository {
    suspend fun getRating(id: String): Float
    suspend fun loadRatingsSequentially(ids:List<String>): List<Pair<String, Float>>
    suspend fun loadRatingsInParallel(ids: List<String>):List<Pair<String, Float>>
}