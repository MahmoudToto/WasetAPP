package org.waset.buyer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels

class MainActivity : ComponentActivity() {
    private val appViewModel: WasetAppViewModel by viewModels {
        WasetAppViewModelFactory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WasetAppGraph.initialize(applicationContext)
        enableEdgeToEdge()
        setContent {
            WasetApp(viewModel = appViewModel)
        }
    }
}
