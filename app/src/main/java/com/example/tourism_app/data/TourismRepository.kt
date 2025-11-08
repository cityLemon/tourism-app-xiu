package com.example.tourism_app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.tourism_app.model.TourismSpot
import com.example.tourism_app.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tourism_preferences")

class TourismRepository(private val context: Context) {
    
    companion object {
        val USERNAME_KEY = stringPreferencesKey("username")
        val IS_LOGGED_IN_KEY = booleanPreferencesKey("is_logged_in")
        val FAVORITES_KEY = stringPreferencesKey("favorites")
    }
    
    // 模拟旅游景点数据
    fun getTourismSpots(): List<TourismSpot> {
        return listOf(
            TourismSpot(
                id = 1,
                name = "故宫博物院",
                description = "中国明清两代的皇家宫殿，世界文化遗产，拥有丰富的历史文物和建筑艺术。",
                location = "北京市东城区",
                imageUrl = "https://images.unsplash.com/photo-1508804052814-cd3ba865a116?w=800",
                rating = 4.8f,
                price = "¥60",
                category = "历史文化"
            ),
            TourismSpot(
                id = 2,
                name = "长城",
                description = "中国古代的军事防御工程，世界七大奇迹之一，体现了中华民族的智慧和毅力。",
                location = "北京市延庆区",
                imageUrl = "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                rating = 4.9f,
                price = "¥45",
                category = "历史古迹"
            ),
            TourismSpot(
                id = 3,
                name = "西湖",
                description = "杭州著名风景区，以其秀丽的湖光山色和众多的名胜古迹闻名中外。",
                location = "浙江省杭州市",
                imageUrl = "https://images.unsplash.com/photo-1537531171145-7ae2f14f1e71?w=800",
                rating = 4.7f,
                price = "免费",
                category = "自然风光"
            ),
            TourismSpot(
                id = 4,
                name = "黄山",
                description = "中国著名山岳风景区，以奇松、怪石、云海、温泉四绝著称于世。",
                location = "安徽省黄山市",
                imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800",
                rating = 4.8f,
                price = "¥230",
                category = "自然风光"
            ),
            TourismSpot(
                id = 5,
                name = "张家界",
                description = "世界自然遗产，以独特的石英砂岩峰林地貌著称，是电影《阿凡达》的取景地。",
                location = "湖南省张家界市",
                imageUrl = "https://images.unsplash.com/photo-1587474260584-136574528ed5?w=800",
                rating = 4.6f,
                price = "¥248",
                category = "自然风光"
            ),
            TourismSpot(
                id = 6,
                name = "九寨沟",
                description = "世界自然遗产，以翠湖、叠瀑、彩林、雪峰、藏情、蓝冰六绝著称。",
                location = "四川省阿坝州",
                imageUrl = "https://images.unsplash.com/photo-1559827260-dc66d52bef19?w=800",
                rating = 4.9f,
                price = "¥169",
                category = "自然风光"
            )
        )
    }
    
    fun getSpotById(id: Int): TourismSpot? {
        return getTourismSpots().find { it.id == id }
    }
    
    // 用户登录状态管理
    val isLoggedIn: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[IS_LOGGED_IN_KEY] ?: false
        }
    
    val currentUsername: Flow<String?> = context.dataStore.data
        .map { preferences ->
            preferences[USERNAME_KEY]
        }
    
    suspend fun login(username: String, password: String): Boolean {
        // 模拟登录验证
        return if (username.isNotEmpty() && password.isNotEmpty()) {
            context.dataStore.edit { preferences ->
                preferences[USERNAME_KEY] = username
                preferences[IS_LOGGED_IN_KEY] = true
            }
            true
        } else {
            false
        }
    }
    
    suspend fun logout() {
        context.dataStore.edit { preferences ->
            preferences[USERNAME_KEY] = ""
            preferences[IS_LOGGED_IN_KEY] = false
        }
    }
    
    suspend fun register(username: String, email: String, password: String): Boolean {
        // 模拟注册
        return if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
            context.dataStore.edit { preferences ->
                preferences[USERNAME_KEY] = username
                preferences[IS_LOGGED_IN_KEY] = true
            }
            true
        } else {
            false
        }
    }
}