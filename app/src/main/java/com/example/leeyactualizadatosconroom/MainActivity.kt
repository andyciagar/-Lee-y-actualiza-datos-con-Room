package com.example.leeyactualizadatosconroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.leeyactualizadatosconroom.ui.navigation.InventoryApp
import com.example.leeyactualizadatosconroom.ui.theme.LeeYActualizaDatosConRoomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LeeYActualizaDatosConRoomTheme {
                InventoryApp()
            }
        }
    }
}
