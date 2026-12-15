package com.adammcneilly.launchersample

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private fun getFormattedTime(): String {
    return DateTimeFormatter.ofPattern("hh\nmm").format(LocalDateTime.now())
}

private fun getFormattedDate(): String {
    return DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy").format(LocalDateTime.now())
}

@Composable
fun DateAndTime(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    var timeText by remember {
        mutableStateOf(
            getFormattedTime(),
        )
    }

    var dateText by remember {
        mutableStateOf(
            getFormattedDate(),
        )
    }

    DisposableEffect(context) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(
                ctx: Context?,
                intent: Intent?,
            ) {
                timeText = getFormattedTime()
                dateText = getFormattedDate()
            }
        }

        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_TIME_TICK)
            addAction(Intent.ACTION_TIME_CHANGED)
            addAction(Intent.ACTION_TIMEZONE_CHANGED)
        }

        context.registerReceiver(receiver, filter)

        onDispose {
            context.unregisterReceiver(receiver)
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier,
    ) {
        Text(
            text = timeText,
            style = MaterialTheme.typography.displayLargeEmphasized,
            color = Color.White,
        )

        Text(
            text = dateText,
            style = MaterialTheme.typography.titleMediumEmphasized,
            color = Color.White,
        )
    }
}
