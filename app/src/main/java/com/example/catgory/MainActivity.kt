package com.example.catgory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.catgory.data.CatgoryApplication
import com.example.catgory.ui.MainScreen
import com.example.catgory.ui.theme.CatgoryTheme
import com.example.catgory.ui.viewmodel.AppViewModelFactory
import kotlin.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModelFactory by lazy {
            val app = application as CatgoryApplication
            AppViewModelFactory(app.container)
        }
        setContent {
            CatgoryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(viewModelFactory)
                }
            }
        }
    }
}

