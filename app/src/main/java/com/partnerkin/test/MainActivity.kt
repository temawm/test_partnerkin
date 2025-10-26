package com.partnerkin.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.partnerkin.test.feature_calendar.presentation.ui.ConferenceListScreen
import com.partnerkin.test.feature_conference_detail.presentation.ui.ConferenceDetailScreen
import com.partnerkin.test.navigation.AppNavGraph
import com.partnerkin.test.ui.theme.Testovoye_partnerkinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Testovoye_partnerkinTheme(
                dynamicColor = false
            ) {
                val navController = rememberNavController()
                AppNavGraph(navController)
            }
        }
    }
}

