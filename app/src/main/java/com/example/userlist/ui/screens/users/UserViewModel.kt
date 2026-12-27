package com.example.userlist.ui.screens.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userlist.data.repository.UserRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {

    private val _state = MutableStateFlow<UsersUiState>(UsersUiState.Loading)
    val state: StateFlow<UsersUiState> = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UsersUiState.Loading
            try {
                val users = repository.getUsers()
                _state.value = UsersUiState.Success(users)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = UsersUiState.Error(
                    e.message ?: "Не удалось загрузить пользователей"
                )
            }
        }
    }
}