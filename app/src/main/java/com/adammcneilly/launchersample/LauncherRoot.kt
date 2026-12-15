package com.adammcneilly.launchersample

import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class LauncherPage {
    Home,
    AppDrawer,
}

@Composable
fun LauncherRoot(
    modifier: Modifier = Modifier,
) {
    val pages = LauncherPage.entries
    val pagerState = rememberPagerState {
        pages.size
    }

    VerticalPager(
        state = pagerState,
        modifier = modifier,
    ) { pageIndex ->
        val launcherPage = pages[pageIndex]

        when (launcherPage) {
            LauncherPage.Home -> {
                HomeScreen()
            }

            LauncherPage.AppDrawer -> {
                AppDrawer(
                    apps = emptyList(),
                    onAppClick = { app ->
                    },
                )
            }
        }
    }
}
