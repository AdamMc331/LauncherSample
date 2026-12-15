package com.adammcneilly.launchersample

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.google.accompanist.drawablepainter.rememberDrawablePainter

private const val APP_DRAWER_COLUMNS = 4

data class App(
    val displayName: String,
    val packageName: String,
    val icon: Drawable,
)

private fun getInstalledApps(
    context: Context,
): List<App> {
    val installedApps = context.packageManager.queryIntentActivities(
        Intent(Intent.ACTION_MAIN, null)
            .addCategory(Intent.CATEGORY_LAUNCHER),
        0,
    )

    return installedApps
        .filter { installedApp ->
            // Make sure to exclude this app
            installedApp.activityInfo.packageName != context.packageName
        }.map { installedApp ->
            App(
                displayName = installedApp.loadLabel(context.packageManager).toString(),
                icon = installedApp.activityInfo.loadIcon(context.packageManager),
                packageName = installedApp.activityInfo.packageName,
            )
        }.sortedBy { app ->
            app.displayName
        }
}

private fun launchApp(
    context: Context,
    app: App,
) {
    val packageManager = context.packageManager
    val launchIntent = packageManager.getLaunchIntentForPackage(app.packageName) ?: return
    launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(launchIntent)
}

@Composable
fun AppDrawer(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val apps by remember(context) {
        mutableStateOf(getInstalledApps(context))
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(APP_DRAWER_COLUMNS),
        contentPadding = WindowInsets.systemBars.asPaddingValues(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxSize(),
    ) {
        items(
            items = apps,
            key = { app ->
                "${app.packageName}.${app.displayName}"
            },
        ) { app ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .clickable {
                        launchApp(
                            context = context,
                            app = app,
                        )
                    },
            ) {
                Image(
                    painter = rememberDrawablePainter(app.icon),
                    contentDescription = app.displayName,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape),
                )

                Text(
                    text = app.displayName,
                    style = MaterialTheme.typography.titleSmall,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    color = Color.White,
                )
            }
        }
    }
}
