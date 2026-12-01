package com.example.vk_course.data.repository


import com.example.vk_course.data.remote.AppsAPIService
import com.example.vk_course.data.ApplicationMapper
import com.example.vk_course.data.local.ApplicationDao
import com.example.vk_course.domain.exceptions.ApplicationIsNotFound
import com.example.vk_course.domain.repository.ApplicationRepository
import com.example.vk_course.domain.model.Application
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ApplicationRepositoryImpl @Inject constructor(
    private val apiService: AppsAPIService,
    private val dbDao: ApplicationDao
) : ApplicationRepository {

    override fun getAllApplications(): Flow<List<Application>> =
        flow {
            val apps = apiService.getAllApps().map { ApplicationMapper.toDomain(it) }
            emit(apps)
        }

    override fun observeAppDetailsFromDB(id: String): Flow<Application?> {
        return dbDao.getByID(id)
            .map { entity ->
                entity?.let { ApplicationMapper.toDomain(it) }
            }
    }

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = dbDao.getByIDOnce(id)
        currentEntity?.let {
            dbDao.updateWishlistStatus(id, !it.isInWishlist)
        }
    }

    override suspend fun refreshAppDetails(id: String) {
        val application = apiService.getApplication(id) ?: throw ApplicationIsNotFound()
        val currentEntity = dbDao.getByIDOnce(id)

        val entity = ApplicationMapper.toDB(application).copy(
            isInWishlist = currentEntity?.isInWishlist ?: false
        )

        if (currentEntity != null) {
            dbDao.update(entity)
        } else dbDao.insert(entity)
    }
}



