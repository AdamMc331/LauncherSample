package com.adammcneilly.launchersample

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(
        savedInstanceState: Bundle?,
    ) {
        super.onCreate(savedInstanceState)

        val apps = getInstalledApps(this)

        setContent {
            enableEdgeToEdge()

            AppDrawer(
                apps = apps,
                onAppClick = { },
            )
        }
    }
}

data class App(
    val displayName: String,
    val packageName: String,
    val icon: Drawable,
)

private fun getInstalledApps(
    context: Context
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
