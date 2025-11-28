package com.example.retrofitexample2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.retrofitexample2.screens.userScreen
import com.example.retrofitexample2.ui.theme.RetrofitExample2Theme
import com.example.retrofitexample2.viewModels.UserViewModel

class MainActivity : ComponentActivity() {

    val miViewModel = UserViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitExample2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    userScreen(modifier = Modifier.padding(innerPadding),miViewModel)
                }
            }
        }
    }
}

