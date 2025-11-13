# 🎵 QMusic

一款现代化的 Android 音乐播放应用，使用 Jetpack Compose 和 Material 3 设计。

## ✨ 特性

- 🎨 Material 3 设计风格
- 📱 响应式自适应布局
- 🎵 本地音乐播放
- ⭐ 收藏功能
- 👤 个人中心
- 📄 完整的法律文档（隐私政策和用户协议）

## 🚀 快速开始

### 环境要求

- Android Studio Hedgehog | 2023.1.1 或更高版本
- JDK 11 或更高版本
- Android SDK API 25+
- Kotlin 2.0.21

### 构建项目

```bash
# 克隆仓库
git clone https://github.com/your-username/QMusic.git
cd QMusic

# 构建 Debug 版本
./gradlew assembleDebug

# 安装到设备
./gradlew installDebug
```

### 在 Android Studio 中运行

1. 打开 Android Studio
2. 选择 "Open an Existing Project"
3. 选择 QMusic 目录
4. 等待 Gradle 同步完成
5. 点击 Run 按钮

## 📱 应用截图

_即将添加_

## 🏗️ 技术栈

- **UI 框架**: Jetpack Compose
- **设计系统**: Material 3
- **语言**: Kotlin
- **架构**: MVVM（计划中）
- **依赖注入**: Hilt（计划中）
- **导航**: Compose Navigation Suite

## 📄 法律文档

QMusic 包含完整的隐私政策和用户协议：

### 在应用中查看

1. 打开应用
2. 点击底部导航栏的"我的"标签
3. 选择"隐私政策"或"用户协议"

### 在线查看

法律文档也部署在 GitHub Pages 上：

- 📋 [法律文档中心](https://your-username.github.io/QMusic/)
- 🔒 [隐私政策](https://your-username.github.io/QMusic/privacy-policy.html)
- 📜 [用户协议](https://your-username.github.io/QMusic/user-agreement.html)

### 部署到 GitHub Pages

详细部署说明请参考：
- [部署指南](DEPLOYMENT.md)
- [部署检查清单](DEPLOYMENT_CHECKLIST.md)
- [法律文档总结](LEGAL_DOCS_SUMMARY.md)

快速部署：
```bash
# 1. 推送代码到 GitHub
git push origin main

# 2. 在 GitHub 仓库设置中启用 GitHub Pages
# Settings > Pages > Source: Deploy from a branch
# Branch: main, Folder: /docs

# 3. 访问您的网站
# https://your-username.github.io/QMusic/
```

## 📂 项目结构

```
QMusic/
├── app/                          # Android 应用
│   └── src/
│       └── main/
│           ├── assets/           # 本地资源（法律文档）
│           ├── java/             # Kotlin 源代码
│           │   └── io/github/qmusic/
│           │       ├── MainActivity.kt
│           │       └── ui/
│           │           ├── PolicyViewerScreen.kt
│           │           ├── ProfileScreen.kt
│           │           └── theme/
│           └── res/              # Android 资源
├── docs/                         # GitHub Pages 网站
│   ├── index.html               # 法律文档首页
│   ├── privacy-policy.html      # 隐私政策
│   └── user-agreement.html      # 用户协议
├── .github/
│   └── workflows/
│       └── pages.yml            # GitHub Actions 配置
└── README.md                    # 本文件
```

## 🛠️ 开发

### 添加新功能

1. 创建新的 Composable 组件
2. 在 MainActivity 中集成
3. 更新导航逻辑
4. 添加必要的字符串资源

### 更新法律文档

1. 编辑 `docs/` 目录下的 HTML 文件
2. 同时更新 `app/src/main/assets/` 目录下的文件
3. 更新"最后更新日期"
4. 提交并推送更改

## 🧪 测试

```bash
# 运行单元测试
./gradlew test

# 运行 Android 测试
./gradlew connectedAndroidTest
```

## 📦 构建发布版本

```bash
# 构建 Release APK
./gradlew assembleRelease

# 构建 Release AAB（用于 Google Play）
./gradlew bundleRelease
```

## 🤝 贡献

欢迎贡献！请遵循以下步骤：

1. Fork 本仓库
2. 创建您的特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交您的更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启一个 Pull Request

## 📝 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- Email: support@qmusic.io
- GitHub: [@qmusic](https://github.com/qmusic)

## 🙏 致谢

- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)
- [Android Developers](https://developer.android.com/)

## 📚 相关文档

- [部署指南](DEPLOYMENT.md) - GitHub Pages 部署详细说明
- [部署检查清单](DEPLOYMENT_CHECKLIST.md) - 部署前后的检查项
- [法律文档总结](LEGAL_DOCS_SUMMARY.md) - 法律文档实施总结
- [docs/README.md](docs/README.md) - GitHub Pages 文档说明

---

**Made with ❤️ using Jetpack Compose**

