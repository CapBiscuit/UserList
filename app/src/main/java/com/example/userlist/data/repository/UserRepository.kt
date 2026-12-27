package com.example.userlist.data.repository

import com.example.userlist.data.network.NetworkModule
import com.example.userlist.data.network.UserApi
import com.example.userlist.data.network.UserEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class UserRepository(
    private val api: UserApi = NetworkModule.userApi
) {

    suspend fun getUsers(): List<UserEntity> = withContext(Dispatchers.IO) {
        val response = api.getUsers()

        if (response.isSuccessful) {
            response.body() ?: emptyList()
        } else {
            val errorBody = response.errorBody()?.string()
            throw IOException(
                "HTTP ${response.code()}: ${errorBody ?: response.message()}"
            )
        }
    }
}