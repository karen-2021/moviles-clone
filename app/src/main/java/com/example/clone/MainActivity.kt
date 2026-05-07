package com.example.clone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.clone.ui.theme.PantallaPrincipal
import com.example.clone.ui.theme.login.LoginScreen
import com.example.clone.viewModel.LoginViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel = LoginViewModel()
            var mostrarHome = remember { mutableStateOf(false) }

            if (mostrarHome.value) {
                PantallaPrincipal()
            } else {
                LoginScreen(
                    viewModel = viewModel,
                    onLoginSuccess = {
                        mostrarHome.value = true
                    }
                )
            }
        }
    }
}
