package com.partnerkin.test.feature_calendar.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.partnerkin.test.R
import com.partnerkin.test.feature_calendar.presentation.components.ConferenceCard
import com.partnerkin.test.feature_calendar.presentation.components.ErrorScreen
import com.partnerkin.test.feature_calendar.presentation.components.LoadingScreen
import com.partnerkin.test.feature_calendar.presentation.intent.ConferenceListScreenIntent
import com.partnerkin.test.feature_calendar.presentation.viewmodel.ConferenceListViewModel
import com.partnerkin.test.feature_calendar.presentation.viewmodel.ScreenState
import org.koin.androidx.compose.getViewModel

@Composable
fun ConferenceListScreen(viewModel: ConferenceListViewModel = getViewModel(), navController: NavHostController) {
    val screenState by viewModel.screenState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.process(ConferenceListScreenIntent.LoadConferences)
    }

    when (screenState) {
        ScreenState.ERROR -> {
            ErrorScreen(viewModel.state.collectAsState().value.error) {
                viewModel.process(ConferenceListScreenIntent.LoadConferences)
            }
        }

        ScreenState.LOADING -> {
            LoadingScreen()
        }

        ScreenState.SUCCESS -> {
            ConferenceList(viewModel, { navController.navigate("conference_details") })
        }
    }

}

@Composable
fun ConferenceList(viewModel: ConferenceListViewModel, onClick: () -> Unit) {

    val conferences by viewModel.state.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.icon_go_back),
                    tint = MaterialTheme.colorScheme.tertiary,
                    contentDescription = null
                )
                Text(
                    modifier = Modifier,
                    text = "Конференции",
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W500
                )
                Icon(
                    painter = painterResource(R.drawable.headphones),
                    tint = MaterialTheme.colorScheme.tertiary,
                    contentDescription = null
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(conferences.conferences) { conf ->
            viewModel.formatMonthYearFromIso(conf.startDate)?.let {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = it,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W600
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            ConferenceCard(
                conf = conf,
                firstDate = viewModel.formatDayMonthShort(conf.startDate),
                secondDate = viewModel.formatDayMonthShort(conf.endDate),
                onClick = onClick
            )
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}





