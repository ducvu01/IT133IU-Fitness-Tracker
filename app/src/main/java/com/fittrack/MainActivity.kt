package com.fittrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fittrack.navigation.FitTrackNavHost
import com.fittrack.ui.theme.FitTrackTheme

/** Single-activity app: all screens are Compose destinations inside [FitTrackNavHost]. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitTrackTheme {
                FitTrackNavHost()
            }
        }
    }
}
