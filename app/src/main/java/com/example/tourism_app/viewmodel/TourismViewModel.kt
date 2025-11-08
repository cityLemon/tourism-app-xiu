package com.example.tourism_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tourism_app.data.TourismRepository
import com.example.tourism_app.model.TourismSpot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class Screen {
    object Home : Screen()
    object Detail : Screen()
    object Login : Screen()
    object Register : Screen()
    object Profile : Screen()
}

data class AppState(
    val currentScreen: Screen = Screen.Home,
    val selectedSpot: TourismSpot? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String = "全部"
)

class TourismViewModel(private val repository: TourismRepository) : ViewModel() {
    
    private val _appState = MutableStateFlow(AppState())
    val appState: StateFlow<AppState> = _appState.asStateFlow()
    
    private val _tourismSpots = MutableStateFlow<List<TourismSpot>>(emptyList())
    val tourismSpots: StateFlow<List<TourismSpot>> = _tourismSpots.asStateFlow()
    
    private val _filteredSpots = MutableStateFlow<List<TourismSpot>>(emptyList())
    val filteredSpots: StateFlow<List<TourismSpot>> = _filteredSpots.asStateFlow()
    
    val isLoggedIn = repository.isLoggedIn
    val currentUsername = repository.currentUsername
    
    init {
        loadTourismSpots()
    }
    
    fun loadTourismSpots() {
        viewModelScope.launch {
            _appState.value = _appState.value.copy(isLoading = true)
            try {
                val spots = repository.getTourismSpots()
                _tourismSpots.value = spots
                _filteredSpots.value = spots
                _appState.value = _appState.value.copy(isLoading = false, errorMessage = null)
            } catch (e: Exception) {
                _appState.value = _appState.value.copy(
                    isLoading = false,
                    errorMessage = "加载数据失败: ${e.message}"
                )
            }
        }
    }
    
    fun navigateTo(screen: Screen, spot: TourismSpot? = null) {
        _appState.value = _appState.value.copy(
            currentScreen = screen,
            selectedSpot = spot
        )
    }
    
    fun updateSearchQuery(query: String) {
        _appState.value = _appState.value.copy(searchQuery = query)
        filterSpots()
    }
    
    fun updateCategory(category: String) {
        _appState.value = _appState.value.copy(selectedCategory = category)
        filterSpots()
    }
    
    private fun filterSpots() {
        val query = _appState.value.searchQuery.lowercase()
        val category = _appState.value.selectedCategory
        
        _filteredSpots.value = _tourismSpots.value.filter { spot ->
            val matchesQuery = spot.name.lowercase().contains(query) ||
                    spot.description.lowercase().contains(query) ||
                    spot.location.lowercase().contains(query)
            
            val matchesCategory = category == "全部" || spot.category == category
            
            matchesQuery && matchesCategory
        }
    }
    
    fun login(username: String, password: String) {
        viewModelScope.launch {
            _appState.value = _appState.value.copy(isLoading = true)
            try {
                val success = repository.login(username, password)
                if (success) {
                    _appState.value = _appState.value.copy(
                        isLoading = false,
                        currentScreen = Screen.Home,
                        errorMessage = null
                    )
                } else {
                    _appState.value = _appState.value.copy(
                        isLoading = false,
                        errorMessage = "登录失败，请检查用户名和密码"
                    )
                }
            } catch (e: Exception) {
                _appState.value = _appState.value.copy(
                    isLoading = false,
                    errorMessage = "登录出错: ${e.message}"
                )
            }
        }
    }
    
    fun register(username: String, email: String, password: String) {
        viewModelScope.launch {
            _appState.value = _appState.value.copy(isLoading = true)
            try {
                val success = repository.register(username, email, password)
                if (success) {
                    _appState.value = _appState.value.copy(
                        isLoading = false,
                        currentScreen = Screen.Home,
                        errorMessage = null
                    )
                } else {
                    _appState.value = _appState.value.copy(
                        isLoading = false,
                        errorMessage = "注册失败，请检查输入信息"
                    )
                }
            } catch (e: Exception) {
                _appState.value = _appState.value.copy(
                    isLoading = false,
                    errorMessage = "注册出错: ${e.message}"
                )
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _appState.value = _appState.value.copy(currentScreen = Screen.Home)
        }
    }
    
    fun clearError() {
        _appState.value = _appState.value.copy(errorMessage = null)
    }
}