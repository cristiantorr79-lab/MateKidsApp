package com.cristian.matekidsapps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.cristian.matekidsapps.ui.navigation.AppNavigation
import com.cristian.matekidsapps.ui.theme.MateKidsAppsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MateKidsAppsTheme {
                AppNavigation()
            }
        }
    }
}