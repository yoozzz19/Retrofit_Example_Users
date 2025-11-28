package com.example.retrofitexample2.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitexample2.data.RetrofitInstance
import com.example.retrofitexample2.data.UserRepository
import com.example.retrofitexample2.responses.UserResponse
import com.example.retrofitexample2.uiState.UserUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private var _user : MutableStateFlow<UserUIState> = MutableStateFlow(UserUIState())
    var user : StateFlow<UserUIState> = _user.asStateFlow()
    var repository: UserRepository = UserRepository()

    fun getUsers(){
        viewModelScope.launch {
            try {
               var response : UserResponse = repository.getUser(_user.value.year,_user.value.month)
                _user.value = _user.value.copy(UserList = response.users)

            }catch (e: Exception){

            }
        }
    }
}