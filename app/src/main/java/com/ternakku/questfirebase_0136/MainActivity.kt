package com.ternakku.questfirebase_0136

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.ternakku.questfirebase_0136.ui.theme.QuestFirebase_0136Theme
import com.ternakku.questfirebase_0136.view.controlNavigasi.DataSiswaApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            QuestFirebase_0136Theme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    DataSiswaApp()
                }
            }
        }
    }
}