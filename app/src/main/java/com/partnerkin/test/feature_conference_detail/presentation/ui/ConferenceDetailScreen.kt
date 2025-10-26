package com.partnerkin.test.feature_conference_detail.presentation.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.partnerkin.test.R
import com.partnerkin.test.core.domain.models.ConferenceDetail
import com.partnerkin.test.feature_calendar.presentation.components.ConferenceTag
import com.partnerkin.test.feature_calendar.presentation.components.ErrorScreen
import com.partnerkin.test.feature_calendar.presentation.components.LoadingScreen
import com.partnerkin.test.feature_calendar.presentation.viewmodel.ScreenState
import com.partnerkin.test.feature_conference_detail.domain.models.RelatedEvent
import com.partnerkin.test.feature_conference_detail.presentation.intent.ConferenceDetailScreenIntent
import com.partnerkin.test.feature_conference_detail.presentation.viewmodel.ConferenceDetailViewModel
import org.koin.androidx.compose.koinViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale


@Composable
fun ConferenceDetailScreen(
    viewModel: ConferenceDetailViewModel = koinViewModel(),
    navController: NavHostController
) {
    val screenState by viewModel.screenState.collectAsState()
    val detailState by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.process(ConferenceDetailScreenIntent.LoadConferences)
    }

    when (screenState) {
        ScreenState.ERROR -> {
            ErrorScreen(viewModel.state.collectAsState().value.error) {
                viewModel.process(ConferenceDetailScreenIntent.LoadConferences)
            }
        }

        ScreenState.LOADING -> {
            LoadingScreen()
        }

        ScreenState.SUCCESS -> {
            ConferenceDetailLoaded(
                detailState.conference,
                relatedEvents = viewModel.generateRelatedEvents(),
                keyFeatures = viewModel.generateKeyFeatures(),
                targetAudience = viewModel.generateTargetAudience(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}


@Composable
private fun ConferenceDetailLoaded(
    conference: ConferenceDetail?,
    relatedEvents: List<RelatedEvent>,
    keyFeatures: List<String>,
    targetAudience: List<String>,
    onBack: () -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.icon_go_back),
                    tint = MaterialTheme.colorScheme.tertiary,
                    contentDescription = null,
                    modifier = Modifier.clickable { onBack() }
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Text(
                text = "Конференция",
                fontSize = 14.sp,
                fontWeight = FontWeight.W400,
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.surface,
            )
        }
        item {
            Spacer(modifier = Modifier.height(4.dp))
        }
        item {
            Text(
                text = conference?.name ?: "Ошибка",
                fontSize = 24.sp,
                fontWeight = FontWeight.W600,
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.surface,
            )
        }
        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
        item {
            AsyncImage(
                model = conference?.image?.url,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            FlowRow(
                modifier = Modifier
                    .height(24.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                conference?.categories?.forEach { tag ->
                    ConferenceTag(tag.name, MaterialTheme.colorScheme.secondary)
                }

            }
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            InfoRow(
                icon = painterResource(R.drawable.uil_schedule),
                text = formatDateRange(conference?.startDate, conference?.endDate)
            )
        }

        item {
            Spacer(modifier = Modifier.height(10.dp))
        }

        item {
            InfoRow(
                icon = painterResource(R.drawable.octicon_location_16),
                text = "${conference?.city}, ${conference?.country}"
            )
        }

        item {
            Spacer(modifier = Modifier.height(28.dp))
        }

        item {
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .padding(horizontal = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Регистрация",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W500
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(28.dp))
        }

        if (relatedEvents.isNotEmpty()) {
            item {
                Text(
                    text = "Связанные события",
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W600,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }


            itemsIndexed(relatedEvents) { index, event ->
                RelatedEventItem(
                    event = event,
                    hasNext = index < relatedEvents.lastIndex
                )
            }

        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
        }

        item {
            Text(
                text = "О событии",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 18.sp,
                fontWeight = FontWeight.W600,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Text(
                text = conference?.about ?: "Ничего нет",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 15.sp,
                fontWeight = FontWeight.W400,
                lineHeight = 22.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Text(
                text = "Ключевые возможности, которые предоставляет ${conference?.type?.name}:",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 16.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                keyFeatures.forEach { feature ->
                    BulletPointItem(text = feature)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Text(
                text = "Кому будет полезна ${conference?.name}:",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 16.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                targetAudience.forEach { audience ->
                    BulletPointItem(text = audience)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Text(
                text = "Приглашаем вас присоединиться к ${conference?.name} и стать частью коллективного стремления реализовать потенциал Ethereum!",
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 15.sp,
                fontWeight = FontWeight.W400,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}


@Composable
private fun InfoRow(
    icon: Painter, text: String?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primaryContainer
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text ?: "Ошибка",
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 16.sp,
            fontWeight = FontWeight.W500
        )
    }
}


@Composable
private fun RelatedEventItem(
    event: RelatedEvent, hasNext: Boolean
) {
    Column {
        Row(
            modifier = Modifier
                .height(32.dp)
                .fillMaxWidth()
                .clickable {}
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            Row(
                verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)
            ) {
                if (event.id == 1) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = " New ",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.W500,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.background(
                            MaterialTheme.colorScheme.secondary, RoundedCornerShape(6.dp)
                        )

                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = event.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W600,
                    color = if (event.id == 1) MaterialTheme.colorScheme.primaryContainer else Color.LightGray
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                event.rating?.let { rating ->
                    Icon(
                        painter = painterResource(R.drawable.star),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = rating.toString(),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.W600,
                        color = Color.Black.copy(alpha = 0.7f)
                    )
                }
                Spacer(modifier = Modifier.width(20.dp))
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(R.drawable.arrow_left),
                    contentDescription = null,
                    tint = if (event.id == 1) MaterialTheme.colorScheme.primaryContainer else Color.LightGray,
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        if (hasNext) {
            Spacer(
                modifier = Modifier
                    .height(1.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(Color.LightGray.copy(alpha = 0.5f))
            )
        }
    }
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun BulletPointItem(
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Text(
            text = "•",
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 24.sp,
            fontWeight = FontWeight.W700,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = text,
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 15.sp,
            fontWeight = FontWeight.W400,
            lineHeight = 22.sp,
            modifier = Modifier.weight(1f)
        )
    }
}

private fun formatDateRange(startDate: String?, endDate: String?): String {

    return try {
        val start = LocalDate.parse(startDate)
        val end = LocalDate.parse(endDate)
        val days = ChronoUnit.DAYS.between(start, end) + 1

        val formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))
        "${start.format(formatter)}, $days ${getDaysWord(days.toInt())}"
    } catch (e: Exception) {
        "$startDate - $endDate"
    }
}

private fun getDaysWord(days: Int): String {
    return when {
        days % 10 == 1 && days % 100 != 11 -> "день"
        days % 10 in 2..4 && days % 100 !in 12..14 -> "дня"
        else -> "дней"
    }
}