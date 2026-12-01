package com.example.vk_course.data.repository

import com.example.vk_course.domain.repository.RatingRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import javax.inject.Inject

class RatingRepositoryImpl @Inject constructor(): RatingRepository {
    override suspend fun getRating(id: String): Float {
        delay(1500)
        return (30..50).random() / 10f
    }

    override suspend fun loadRatingsSequentially(ids:List<String>): List<Pair<String, Float>> {
        return  ids.map { id -> id to getRating(id) }
    }

    override suspend fun loadRatingsInParallel(ids: List<String>) =
        coroutineScope {
            ids.map { id -> async { id to getRating(id) } }.awaitAll()
        }
}