package kz.rusmen.almatyplaces.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kz.rusmen.almatyplaces.R
import kz.rusmen.almatyplaces.data.local.LocalCategoriesDataProvider
import kz.rusmen.almatyplaces.ui.screens.Categories
import kz.rusmen.almatyplaces.ui.screens.CategoriesPlaces
import kz.rusmen.almatyplaces.ui.screens.CategoriesPlacesDetail
import kz.rusmen.almatyplaces.ui.screens.Detail
import kz.rusmen.almatyplaces.ui.screens.Places

enum class AlmatyPlacesScreen {
    CATEGORIES,
    PLACES,
    DETAIL,
    CATEGORIES_PLACES,
    CATEGORIES_PLACES_DETAIL
}

enum class WindowSize {
    COMPACT,
    MEDIUM,
    EXPANDED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlmatyPlacesAppBar(
    currentScreen: AlmatyPlacesScreen,
    categoryIcon: Int,
    categoryTitle: Int,
    placeTitle: Int,
    canNavigateBack: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    CenterAlignedTopAppBar(
        title = {
            when (currentScreen) {
                AlmatyPlacesScreen.PLACES -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(categoryIcon),
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(categoryTitle),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }
                AlmatyPlacesScreen.DETAIL -> {
                    Text(
                        text = stringResource(placeTitle),
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
                else -> {
                    Text(
                        text = stringResource(R.string.app_header),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        },
        modifier = modifier
    )
}

@Composable
fun AlmatyPlacesApp(
    windowWidth: WindowWidthSizeClass
) {
    val viewModel: PlaceViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val navController: NavHostController = rememberNavController()

    val windowSize = when (windowWidth) {
        WindowWidthSizeClass.Compact -> WindowSize.COMPACT
        WindowWidthSizeClass.Medium -> WindowSize.MEDIUM
        WindowWidthSizeClass.Expanded -> WindowSize.EXPANDED
        else -> WindowSize.COMPACT
    }

    val backStackEntry by navController.currentBackStackEntryAsState()

    LaunchedEffect(backStackEntry) {
        val route = backStackEntry?.destination?.route ?: AlmatyPlacesScreen.CATEGORIES.name
        viewModel.updateCurrentScreen(AlmatyPlacesScreen.valueOf(route))
    }

    LaunchedEffect(windowWidth) {
        when (windowWidth) {
            WindowWidthSizeClass.Compact -> {
                if (uiState.currentScreen == AlmatyPlacesScreen.CATEGORIES_PLACES_DETAIL ||
                    uiState.currentScreen == AlmatyPlacesScreen.CATEGORIES_PLACES ||
                    uiState.currentScreen == AlmatyPlacesScreen.DETAIL) {
                    // create new stack for Compact
                    navController.navigate(AlmatyPlacesScreen.CATEGORIES.name) {
                        popUpTo(0) { inclusive = true }
                    }
                    navController.navigate(AlmatyPlacesScreen.PLACES.name) { launchSingleTop = true }
                    if (uiState.currentScreen == AlmatyPlacesScreen.CATEGORIES_PLACES_DETAIL ||
                        uiState.currentScreen == AlmatyPlacesScreen.DETAIL) {
                        navController.navigate(AlmatyPlacesScreen.DETAIL.name) {
                            launchSingleTop = true
                        }
                    }
                    // create new stack for Compact
                }
            }
            WindowWidthSizeClass.Medium -> {
                navController.navigate(AlmatyPlacesScreen.CATEGORIES_PLACES.name) {
                    launchSingleTop = true
                    popUpTo(0)
                }
            }
            WindowWidthSizeClass.Expanded -> {
                navController.navigate(AlmatyPlacesScreen.CATEGORIES_PLACES_DETAIL.name) {
                    launchSingleTop = true
                    popUpTo(0)
                }
            }
        }
    }

    val handleBackNavigation = {
        navController.navigateUp()
    }

    Scaffold(
        topBar = {
            AlmatyPlacesAppBar(
                currentScreen = uiState.currentScreen,
                categoryIcon = uiState.currentCategory.icon,
                categoryTitle = uiState.currentCategory.title,
                placeTitle = uiState.currentPlace.title,
                canNavigateBack = navController.previousBackStackEntry != null,
                onBack = { handleBackNavigation() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = when (windowSize) {
                WindowSize.COMPACT -> AlmatyPlacesScreen.CATEGORIES.name
                WindowSize.MEDIUM -> AlmatyPlacesScreen.CATEGORIES_PLACES.name
                WindowSize.EXPANDED -> AlmatyPlacesScreen.CATEGORIES_PLACES_DETAIL.name
            },
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = AlmatyPlacesScreen.CATEGORIES.name) {
                Categories(
                    categories = LocalCategoriesDataProvider.getAllCategories(),
                    selectedCategoryId = uiState.currentCategory.id,
                    onClick = {
                        viewModel.updateCurrentCategory(it)
                        navController.navigate(AlmatyPlacesScreen.PLACES.name)
                    }
                )
            }
            composable(route = AlmatyPlacesScreen.PLACES.name) {
                Places(
                    places = uiState.currentPlaceList,
                    selectedPlaceId = uiState.currentPlace.id,
                    onClick = {
                        viewModel.updateCurrentPlace(it)
                        navController.navigate(AlmatyPlacesScreen.DETAIL.name)
                    }
                )
            }
            composable(route = AlmatyPlacesScreen.DETAIL.name) {
                BackHandler(enabled = windowWidth == WindowWidthSizeClass.Compact) {
                    handleBackNavigation()
                }
                Detail(
                    place = uiState.currentPlace
                )
            }
            composable(route = AlmatyPlacesScreen.CATEGORIES_PLACES.name) {
                CategoriesPlaces(
                    categories = LocalCategoriesDataProvider.getAllCategories(),
                    selectedCategoryId = uiState.currentCategory.id,
                    onCategoryClick = {
                        viewModel.updateCurrentCategory(it)
                    },
                    places = uiState.currentPlaceList,
                    selectedPlaceId = uiState.currentPlace.id,
                    onPlaceClick = {
                        viewModel.updateCurrentPlace(it)
                        navController.navigate(AlmatyPlacesScreen.DETAIL.name)
                    }
                )
            }
            composable(route = AlmatyPlacesScreen.CATEGORIES_PLACES_DETAIL.name) {
                CategoriesPlacesDetail(
                    categories = LocalCategoriesDataProvider.getAllCategories(),
                    selectedCategoryId = uiState.currentCategory.id,
                    onCategoryClick = {
                        viewModel.updateCurrentCategory(it)
                    },
                    places = uiState.currentPlaceList,
                    selectedPlaceId = uiState.currentPlace.id,
                    onPlaceClick = {
                        viewModel.updateCurrentPlace(it)
                    },
                    place = uiState.currentPlace,
                    isLargeScreen = true
                )
            }
        }
    }
}
