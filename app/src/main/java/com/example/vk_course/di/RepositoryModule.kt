package com.example.vk_course.di

import com.example.vk_course.domain.repository.ApplicationRepository
import com.example.vk_course.data.repository.ApplicationRepositoryImpl
import com.example.vk_course.data.repository.RatingRepositoryImpl
import com.example.vk_course.domain.repository.RatingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun provideApplicationRepository(
        implementation: ApplicationRepositoryImpl
    ): ApplicationRepository

    @Binds
    @Singleton
    abstract fun provideRatingRepository(
        implementation: RatingRepositoryImpl
    ): RatingRepository
}