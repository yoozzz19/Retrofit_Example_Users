package com.example.retrofitexample2.uiState

import com.example.retrofitexample2.models.User

data class UserUIState(
    val UserList : List<User> = emptyList(),
    val year : Int = 0,
    val month : Int = 0
)
