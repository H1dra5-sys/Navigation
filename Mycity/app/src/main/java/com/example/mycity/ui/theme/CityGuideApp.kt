package com.example.mycity.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mycity.data.SpotsRepository
import com.example.mycity.model.SpotCategory
import com.example.mycity.ui.CategoriesScreen
import com.example.mycity.ui.GuideViewModel
import com.example.mycity.ui.SpotDetailScreen
import com.example.mycity.ui.SpotsListScreen

enum class GuideRoute {
    Categories,
    Spots,
    Detail
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityGuideApp(
    windowSize: WindowWidthSizeClass,
    viewModel: GuideViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val spotsInCategory = SpotsRepository.getByCategory(uiState.activeCategory)

    when (windowSize) {
        WindowWidthSizeClass.Expanded -> {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet(modifier = Modifier.width(220.dp)) {
                        Text(
                            text = "Гид по Кемерово",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                        SpotCategory.entries.forEach { category ->
                            NavigationDrawerItem(
                                label = { Text(category.title) },
                                icon = { Icon(category.icon, contentDescription = category.title) },
                                selected = category == uiState.activeCategory,
                                onClick = { viewModel.selectCategory(category) },
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    SpotsListScreen(
                        spots = spotsInCategory,
                        selectedSpotId = uiState.activeSpot.id,
                        onSpotClick = { viewModel.selectSpot(it) },
                        modifier = Modifier.weight(1f)
                    )
                    SpotDetailScreen(
                        spot = uiState.activeSpot,
                        onBack = {},
                        isFullScreen = false,
                        modifier = Modifier.weight(1.2f)
                    )
                }
            }
        }

        WindowWidthSizeClass.Medium -> {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail {
                    SpotCategory.entries.forEach { category ->
                        NavigationRailItem(
                            selected = category == uiState.activeCategory,
                            onClick = { viewModel.selectCategory(category) },
                            icon = { Icon(category.icon, contentDescription = category.title) },
                            label = { Text(category.title) }
                        )
                    }
                }
                SpotsListScreen(
                    spots = spotsInCategory,
                    selectedSpotId = uiState.activeSpot.id,
                    onSpotClick = { viewModel.selectSpot(it) },
                    modifier = Modifier.weight(1f)
                )
                SpotDetailScreen(
                    spot = uiState.activeSpot,
                    onBack = {},
                    isFullScreen = false,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        else -> {
            val navController = rememberNavController()
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = GuideRoute.valueOf(
                backStackEntry?.destination?.route ?: GuideRoute.Categories.name
            )

            val topBarTitle = when (currentRoute) {
                GuideRoute.Categories -> "Гид по Кемерово"
                GuideRoute.Spots -> uiState.activeCategory.title
                GuideRoute.Detail -> uiState.activeSpot.title
            }

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(topBarTitle) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        navigationIcon = {
                            if (navController.previousBackStackEntry != null) {
                                IconButton(onClick = { navController.navigateUp() }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Назад"
                                    )
                                }
                            }
                        }
                    )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = GuideRoute.Categories.name,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(GuideRoute.Categories.name) {
                        CategoriesScreen(
                            onCategoryClick = { category ->
                                viewModel.selectCategory(category)
                                navController.navigate(GuideRoute.Spots.name)
                            }
                        )
                    }
                    composable(GuideRoute.Spots.name) {
                        SpotsListScreen(
                            spots = spotsInCategory,
                            onSpotClick = { spot ->
                                viewModel.selectSpot(spot)
                                navController.navigate(GuideRoute.Detail.name)
                            }
                        )
                    }
                    composable(GuideRoute.Detail.name) {
                        SpotDetailScreen(
                            spot = uiState.activeSpot,
                            onBack = { navController.navigateUp() },
                            isFullScreen = true
                        )
                    }
                }
            }
        }
    }
}
