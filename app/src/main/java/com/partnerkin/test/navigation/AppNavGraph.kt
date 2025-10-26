package com.partnerkin.test.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.partnerkin.test.core.domain.models.ConferenceDetail
import com.partnerkin.test.feature_calendar.presentation.ui.ConferenceListScreen
import com.partnerkin.test.feature_conference_detail.presentation.ui.ConferenceDetailScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController, "conferences" ) {
        composable("conferences") {
            ConferenceListScreen(navController = navController)
        }
        composable( "conference_details") {
            ConferenceDetailScreen(navController =navController)
        }

    }

}