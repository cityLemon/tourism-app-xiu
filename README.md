# 旅游应用 (Tourism App)

一个基于Android Jetpack Compose开发的旅游应用，提供景点浏览、搜索、详情查看和用户登录注册功能。

## 项目概述

本应用是一个现代化的Android旅游应用，采用最新的Jetpack Compose框架构建，提供流畅的用户体验和丰富的功能。

### 主要功能

- 🏛️ 景点列表展示
- 🔍 景点搜索和分类筛选
- 📱 景点详情页面
- 👤 用户登录注册
- 💾 数据本地存储
- ⚡ 错误处理和用户反馈
- 🎨 现代化UI设计

## 技术栈

- **开发语言**: Kotlin
- **UI框架**: Jetpack Compose
- **架构模式**: MVVM (Model-View-ViewModel)
- **数据存储**: SharedPreferences
- **依赖管理**: Gradle
- **图片加载**: Coil
- **导航**: Navigation Compose

## 项目结构

```
app/src/main/java/com/example/tourism_app/
├── data/
│   ├── TourismSpot.kt          # 数据模型
│   └── TourismRepository.kt    # 数据仓库
├── ui/
│   ├── MainScreen.kt          # 主界面
│   ├── DetailScreen.kt        # 详情页
│   ├── AuthScreen.kt          # 登录注册
│   ├── ProfileScreen.kt       # 个人中心
│   └── CommonComponents.kt    # 公共组件
├── viewmodel/
│   └── TourismViewModel.kt    # 视图模型
└── MainActivity.kt            # 应用入口
```

## 功能模块

### 1. 景点列表展示
- 展示热门旅游景点
- 显示景点图片、名称、评分、位置
- 支持分类筛选（历史文化、历史古迹、自然风光）
- 搜索功能

### 2. 景点详情页面
- 高清景点图片展示
- 详细信息（评分、位置、价格、分类）
- 景点描述
- 操作按钮（分享、收藏、地图、预订）

### 3. 用户系统
- 用户注册
- 用户登录
- 登录状态保持
- 个人中心

### 4. 数据管理
- SharedPreferences本地存储
- 用户登录信息保存
- 收藏功能（待实现）

### 5. 错误处理
- 网络错误提示
- 表单验证错误
- 加载状态显示
- 用户操作反馈

## 安装和运行

### 环境要求
- Android Studio Arctic Fox 或更高版本
- Android SDK 24 或更高版本
- Kotlin 1.8 或更高版本

### 运行步骤
1. 克隆项目到本地
2. 在Android Studio中打开项目
3. 等待Gradle同步完成
4. 连接Android设备或启动模拟器
5. 点击运行按钮

### 构建命令
```bash
# 构建调试版本
./gradlew assembleDebug

# 安装到设备
./gradlew installDebug
```

## 使用说明

### 首次使用
1. 打开应用后进入主界面
2. 可以浏览景点列表
3. 点击景点卡片查看详情
4. 点击右上角用户图标进行登录

### 搜索功能
- 在顶部搜索框输入关键词
- 支持按景点名称搜索

### 分类筛选
- 点击顶部分类标签
- 支持按历史文化、历史古迹、自然风光筛选

### 用户功能
- 点击用户图标进入登录页面
- 新用户可以选择注册
- 登录后可以访问个人中心
- 支持退出登录

## 数据模型

### TourismSpot（景点）
```kotlin
data class TourismSpot(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val imageUrl: String,
    val rating: Float,
    val price: String,
    val category: String,
    val isFavorite: Boolean = false
)
```

### User（用户）
```kotlin
data class User(
    val username: String,
    val email: String,
    val password: String
)
```

## 主要依赖

```kotlin
// UI
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.compose.ui:ui-tooling-preview")

// Navigation
implementation("androidx.navigation:navigation-compose")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose")
implementation("androidx.lifecycle:lifecycle-livedata-ktx")

// 图片加载
implementation("io.coil-kt:coil-compose")

// 数据存储
implementation("androidx.datastore:datastore-preferences")

// 图标
implementation("androidx.compose.material:material-icons-extended")
```

## 待完善功能

- [ ] 地图导航功能
- [ ] 分享功能
- [ ] 收藏功能
- [ ] 行程规划
- [ ] 在线支付
- [ ] 多语言支持
- [ ] 离线缓存

## 开发团队

- 开发者: AI Assistant
- 开发时间: 2024年
- 项目类型: Android旅游应用

## 许可证

本项目采用MIT许可证，详见LICENSE文件。

## 联系方式

如有问题或建议，欢迎提交Issue或Pull Request。

---

**注意**: 这是一个演示项目，用于展示Android开发技能。实际应用中可能需要更多的安全考虑和错误处理。