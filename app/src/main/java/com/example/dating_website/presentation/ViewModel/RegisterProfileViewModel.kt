package com.example.dating_website.presentation.ViewModel
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dating_website.data.repository.ProfileRepositoryImpl
import com.example.dating_website.domain.model.Gender
import com.example.dating_website.domain.model.Interest
import com.example.dating_website.domain.usecase.CreateProfileResult
import com.example.dating_website.domain.usecase.CreateProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RegisterProfileState {
    data object Idle : RegisterProfileState()
    data object Loading : RegisterProfileState()
    data object Success : RegisterProfileState()
    data class Error(val message: String) : RegisterProfileState()
}
class RegisterProfileViewModel {
}