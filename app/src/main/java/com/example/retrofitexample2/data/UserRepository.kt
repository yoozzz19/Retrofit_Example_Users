package com.example.retrofitexample2.data

import com.example.retrofitexample2.responses.UserResponse

class UserRepository {

    var api : ApiUsers = RetrofitInstance.API

    suspend fun getUser(year: Int, month: Int): UserResponse{
        val response: UserResponse = api.getUsers(year,month)
        return response
    }
}