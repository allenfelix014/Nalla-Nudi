package com.nallanudi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.fillMaxSize
import com.nallanudi.app.util.TTSManager
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.nallanudi.app.ui.screens.NallaNudiApp
import com.nallanudi.app.ui.theme.NallaNudiTheme
import com.nallanudi.app.ui.theme.SoftCream
import com.nallanudi.app.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = application as NallaNudiApplication
                val repository = app.repository
                val ttsManager = TTSManager(app)
                return MainViewModel(repository, ttsManager) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NallaNudiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SoftCream,
                ) {
                    NallaNudiApp(viewModel = viewModel)
                }
            }
        }
    }
}
