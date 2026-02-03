package com.example.sduihomework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import com.example.sduihomework.service.SduiService
import com.example.sduihomework.ui.SduiScreen
import com.example.sduihomework.ui.theme.SduihomeworkTheme

class MainActivity : ComponentActivity() {

    private val sduiService = SduiService(useMockData = true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SduihomeworkTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SduiScreen(
                        sduiService = sduiService,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}