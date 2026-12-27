package com.example.userlist.ui.screens.users

import com.example.userlist.data.network.UserEntity

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<UserEntity>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}