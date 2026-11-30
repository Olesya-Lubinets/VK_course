package com.example.vk_course.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vk_course.domain.repository.ApplicationRepository
import com.example.vk_course.domain.model.Application
import com.example.vk_course.domain.repository.RatingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@HiltViewModel
class ApplicationViewModel @Inject constructor(
    private val repository: ApplicationRepository,
    private val ratingRepository: RatingRepository
) :
    ViewModel() {

    val listOfApplications: StateFlow<AppListState> =
        repository.getAllApplications().mapLatest<List<Application>, AppListState> { applications ->
            val idList = applications.map { it.id }
            val ratingMap = ratingRepository.loadRatingsInParallel(idList).toMap()
            val applicationsWithRating =
                applications.map { app -> app.copy(rating = ratingMap[app.id]) }
            AppListState.Success(applicationsWithRating)
        }
            .catch { emit(AppListState.Error) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = AppListState.Loading
            )
}


