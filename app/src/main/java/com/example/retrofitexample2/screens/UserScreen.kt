package com.example.retrofitexample2.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.retrofitexample2.viewModels.UserViewModel

@Composable
fun userScreen(
    modifier: Modifier = Modifier,
    viewModel : UserViewModel
){
    var state = viewModel.user.collectAsState()

    TextField(
        value = state.value.year.toString(),
        onValueChange = {year->state.value.year}
    )
    TextField(
        value= state.value.month.toString(),
        onValueChange = {month -> state.value.month}
    )

    Button(
        onClick = {
            viewModel.getUsers()
        }
    ) { Text("Clickeame") }

    LazyColumn {

        items(state.value.UserList){user->
            Text("${user.name} ${user.age}")
        }
    }
}

