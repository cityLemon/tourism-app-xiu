package com.example.tourism_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tourism_app.data.TourismRepository
import com.example.tourism_app.ui.*
import com.example.tourism_app.viewmodel.Screen
import com.example.tourism_app.viewmodel.TourismViewModel
import com.example.tourism_app.ui.theme.TourismAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TourismAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TourismApp()
                }
            }
        }
    }
}

@Composable
fun TourismApp() {
    val context = LocalContext.current
    val repository = TourismRepository(context)
    val viewModel: TourismViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return TourismViewModel(repository) as T
            }
        }
    )
    
    val appState by viewModel.appState.collectAsState()
    val tourismSpots by viewModel.filteredSpots.collectAsState()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState(false)
    val currentUsername by viewModel.currentUsername.collectAsState("")
    
    // 错误提示
    if (appState.errorMessage != null) {
        ErrorSnackbar(
            message = appState.errorMessage!!,
            onDismiss = { viewModel.clearError() }
        )
    }
    
    // 加载对话框
    if (appState.isLoading) {
        LoadingDialog(
            message = "处理中...",
            onDismissRequest = { }
        )
    }
    
    // 根据当前屏幕显示不同内容
    when (appState.currentScreen) {
        is Screen.Home -> {
            MainScreen(
                appState = appState,
                spots = tourismSpots,
                onSpotClick = { spot ->
                    viewModel.navigateTo(Screen.Detail, spot)
                },
                onSearchQueryChange = viewModel::updateSearchQuery,
                onCategoryChange = viewModel::updateCategory,
                onNavigateToProfile = {
                    if (isLoggedIn) {
                        viewModel.navigateTo(Screen.Profile)
                    } else {
                        viewModel.navigateTo(Screen.Login)
                    }
                },
                onNavigateToLogin = {
                    viewModel.navigateTo(Screen.Login)
                },
                isLoggedIn = isLoggedIn,
                currentUsername = currentUsername
            )
        }
        
        is Screen.Detail -> {
            appState.selectedSpot?.let { spot ->
                DetailScreen(
                    spot = spot,
                    onBackClick = {
                        viewModel.navigateTo(Screen.Home)
                    },
                    onNavigateToMap = {
                        // TODO: 实现地图导航
                    },
                    onShareClick = {
                        // TODO: 实现分享功能
                    },
                    onFavoriteClick = {
                        // TODO: 实现收藏功能
                    }
                )
            }
        }
        
        is Screen.Login -> {
            LoginScreen(
                onLoginClick = { username, password ->
                    viewModel.login(username, password)
                },
                onNavigateToRegister = {
                    viewModel.navigateTo(Screen.Register)
                },
                onBackClick = {
                    viewModel.navigateTo(Screen.Home)
                },
                isLoading = appState.isLoading,
                errorMessage = appState.errorMessage
            )
        }
        
        is Screen.Register -> {
            RegisterScreen(
                onRegisterClick = { username, email, password ->
                    viewModel.register(username, email, password)
                },
                onNavigateToLogin = {
                    viewModel.navigateTo(Screen.Login)
                },
                onBackClick = {
                    viewModel.navigateTo(Screen.Home)
                },
                isLoading = appState.isLoading,
                errorMessage = appState.errorMessage
            )
        }
        
        is Screen.Profile -> {
            if (isLoggedIn && currentUsername != null && currentUsername!!.isNotEmpty()) {
                ProfileScreen(
                    username = currentUsername!!,
                    onLogoutClick = {
                        viewModel.logout()
                    },
                    onBackClick = {
                        viewModel.navigateTo(Screen.Home)
                    },
                    onMyFavoritesClick = {
                        // TODO: 实现收藏夹功能
                    },
                    onMyTripsClick = {
                        // TODO: 实现行程功能
                    },
                    onSettingsClick = {
                        // TODO: 实现设置功能
                    }
                )
            } else {
                // 如果未登录，跳转到登录页面
                LaunchedEffect(Unit) {
                    viewModel.navigateTo(Screen.Login)
                }
            }
        }
    }
}