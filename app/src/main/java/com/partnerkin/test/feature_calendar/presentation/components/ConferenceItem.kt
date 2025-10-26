package com.partnerkin.test.feature_calendar.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.partnerkin.test.R
import com.partnerkin.test.core.domain.models.Conference


@Composable
fun ConferenceCard(
    conf: Conference,
    firstDate: Pair<String?,String?>?,
    secondDate: Pair<String?,String?>?,
    onClick: () -> Unit
) {

    val canceledConference = conf.status == "canceled"

    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (canceledConference) colors.errorContainer else colors.secondary)
            .clickable {
                onClick()
            }
    ) {

        if (canceledConference) {
            Spacer(modifier = Modifier.height(10.dp))
            CanceledConference()
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            text = conf.title,
            color = colors.surface,
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(104.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.secondary)

        ) {
            ConferenceImage(Modifier.weight(1f), url = conf.image?.url ?: "")
            ConferenceDate(Modifier.weight(1f), canceledConference = canceledConference, firstDate = firstDate, secondDate = secondDate)
        }
        Spacer(modifier = Modifier.height(24.dp))
        FlowRow (
            modifier = Modifier
                .height(24.dp)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            conf.categories?.forEach { tag ->
                ConferenceTag(tag.name)
            }

        }
        Spacer(modifier = Modifier.height(16.dp))
        ConferencePlace("${conf.city}, ${conf.country}")
        Spacer(modifier = Modifier.height(24.dp))



    }
}

@Composable
fun ConferenceImage(
    modifier: Modifier,
    url: String
) {
    AsyncImage(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Red),
        model = url,
        contentDescription = null
    )
}

@Composable
fun ConferenceDate(modifier: Modifier, canceledConference: Boolean = true, firstDate: Pair<String?, String?>?, secondDate: Pair<String?, String?>?) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .background(if (canceledConference) MaterialTheme.colorScheme.error.copy(alpha = 0.12f) else MaterialTheme.colorScheme.secondaryContainer, ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,

        ) {
        ConferenceTimeColumn(time = firstDate?.first, month = firstDate?.second)
        Text(
            modifier = Modifier
                .padding(bottom = 25.dp)
                .padding(horizontal = 4.dp),
            text = "-",
            fontSize = 40.sp,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.Light
        )
        ConferenceTimeColumn(time = secondDate?.first, month = secondDate?.second)

    }
}

@Composable
fun ConferenceTimeColumn(
    time: String?,
    month: String?,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = time ?: "Ошикбка",
            fontSize = 40.sp,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.W300
        )
        Text(
            text = month ?: "Ошикбка",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.tertiary,
            fontWeight = FontWeight.W400
        )
    }
}

@Composable
fun ConferenceTag(tag: String, bgColor: Color = MaterialTheme.colorScheme.primary) {
    Row(
        modifier = Modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(60.dp))
            .background(bgColor)
    ) {
        Text(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 10.dp),
            text = tag,
            color = MaterialTheme.colorScheme.surface,
            fontWeight = FontWeight.W600,
            fontSize = 11.sp
        )
    }
}

@Composable
fun ConferencePlace(place: String) {
    Row(
        modifier = Modifier
            .height(24.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.point),
            modifier = Modifier.size(16.dp),
            contentDescription = null,
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = place,
            color = MaterialTheme.colorScheme.surface,
            fontWeight = FontWeight.W400,
            fontSize = 14.sp
        )
    }
}

@Composable
fun CanceledConference() {
    Row(
        modifier = Modifier
            .height(24.dp)
            .padding(horizontal = 16.dp)
            .border(1.dp, MaterialTheme.colorScheme.error, RoundedCornerShape(60.dp)),
        verticalAlignment = Alignment.CenterVertically,

        ) {
        Spacer(modifier = Modifier.width(10.dp))
        Icon(
            painter = painterResource(R.drawable.ph_lightning_bold),
            modifier = Modifier.size(12.dp),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = "Отменено",
            color = MaterialTheme.colorScheme.error,
            fontWeight = FontWeight.W600,
            fontSize = 11.sp
        )
        Spacer(modifier = Modifier.width(10.dp))
    }


}