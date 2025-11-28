package com.example.retrofitexample2.data

import com.example.retrofitexample2.responses.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path
import java.time.Month

interface ApiUsers {
    @GET("user/{year}/{month}")
    suspend fun getUsers(@Path("year")year:Int,@Path("month")month: Int): UserResponse
}