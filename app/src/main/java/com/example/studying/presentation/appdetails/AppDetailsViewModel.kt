package com.example.studying.presentation.appdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studying.data.AppApi
import com.example.studying.data.AppDetailsMapper
import com.example.studying.data.AppDetailsRepositoryImpl
import com.example.studying.domain.GetAppDetailsUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AppDetailsViewModel: ViewModel(){
    private val getAppDetailsUseCase = GetAppDetailsUseCase(
        repository = AppDetailsRepositoryImpl(
            api = AppApi(),
            mapper = AppDetailsMapper()
        )
    )
    private val _state = MutableStateFlow(AppDetailsState())
    val state = _state.asStateFlow()

    fun getAppDetails(id: String){
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true)
            val appDetails = getAppDetailsUseCase(id)
            //delay(2.seconds)
            _state.value = _state.value.copy(
                loading = false,
                details = appDetails
            )
        }
    }
}