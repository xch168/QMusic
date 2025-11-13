# QMusic 法律文档实施总结

## 📋 项目概述

本项目为 QMusic Android 音乐应用添加了完整的隐私政策和用户协议功能，包括：
- Android 应用内集成
- GitHub Pages 网站部署

## ✅ 已完成的工作

### 1. Android 应用集成

#### 创建的文件
- `app/src/main/assets/privacy_policy.html` - 隐私政策（应用内版本）
- `app/src/main/assets/user_agreement.html` - 用户协议（应用内版本）
- `app/src/main/java/io/github/qmusic/ui/PolicyViewerScreen.kt` - 政策查看器组件
- `app/src/main/java/io/github/qmusic/ui/ProfileScreen.kt` - Profile 页面

#### 修改的文件
- `app/src/main/java/io/github/qmusic/MainActivity.kt` - 添加导航和页面集成
- `app/src/main/res/values/strings.xml` - 添加中文字符串资源

#### 功能特性
- ✅ 使用 WebView 显示 HTML 格式的法律文档
- ✅ Material 3 设计风格
- ✅ 完整的导航支持（返回按钮）
- ✅ 从 Profile 页面访问
- ✅ 支持离线查看（本地 assets）

### 2. GitHub Pages 网站

#### 创建的文件
- `docs/index.html` - 法律文档中心首页
- `docs/privacy-policy.html` - 隐私政策（网页版）
- `docs/user-agreement.html` - 用户协议（网页版）
- `docs/README.md` - 文档说明
- `docs/CNAME.example` - 自定义域名模板
- `docs/preview.sh` - 本地预览脚本
- `.github/workflows/pages.yml` - GitHub Actions 自动部署配置
- `DEPLOYMENT.md` - 详细部署指南

#### 网站特性
- ✅ 响应式设计（支持移动端和桌面端）
- ✅ 现代化渐变背景和卡片设计
- ✅ 优雅的排版和间距
- ✅ 易于导航的界面
- ✅ 完整的中文内容
- ✅ 无需构建工具，纯静态 HTML

## 🚀 如何使用

### Android 应用

1. **运行应用**
   ```bash
   ./gradlew assembleDebug
   # 或在 Android Studio 中运行
   ```

2. **访问法律文档**
   - 打开应用
   - 点击底部导航栏的"我的"标签
   - 点击"隐私政策"或"用户协议"

### GitHub Pages 部署

#### 快速部署（3 步）

1. **推送代码到 GitHub**
   ```bash
   git add .
   git commit -m "Add legal documents"
   git push origin main
   ```

2. **配置 GitHub Pages**
   - 进入仓库 Settings > Pages
   - Source: `Deploy from a branch`
   - Branch: `main`
   - Folder: `/docs`
   - 点击 Save

3. **访问网站**
   - 等待 1-3 分钟
   - 访问 `https://<username>.github.io/<repository>/`

#### 使用 GitHub Actions（推荐）

1. **启用 GitHub Actions**
   - 进入仓库 Settings > Pages
   - Source: 选择 `GitHub Actions`

2. **自动部署**
   - 每次推送到 main 分支会自动部署
   - 可在 Actions 标签查看部署状态

### 本地预览网站

```bash
cd docs
./preview.sh
# 访问 http://localhost:8000
```

或使用 Python：
```bash
cd docs
python3 -m http.server 8000
```

## 📁 文件结构

```
QMusic/
├── app/
│   └── src/
│       └── main/
│           ├── assets/
│           │   ├── privacy_policy.html      # 应用内隐私政策
│           │   └── user_agreement.html      # 应用内用户协议
│           ├── java/io/github/qmusic/
│           │   ├── MainActivity.kt          # 主活动（已更新）
│           │   └── ui/
│           │       ├── PolicyViewerScreen.kt  # 政策查看器
│           │       └── ProfileScreen.kt       # Profile 页面
│           └── res/
│               └── values/
│                   └── strings.xml          # 字符串资源（已更新）
├── docs/                                    # GitHub Pages 网站
│   ├── index.html                          # 首页
│   ├── privacy-policy.html                 # 隐私政策
│   ├── user-agreement.html                 # 用户协议
│   ├── README.md                           # 文档说明
│   ├── CNAME.example                       # 自定义域名模板
│   └── preview.sh                          # 本地预览脚本
├── .github/
│   └── workflows/
│       └── pages.yml                       # GitHub Actions 配置
├── DEPLOYMENT.md                           # 部署指南
└── LEGAL_DOCS_SUMMARY.md                   # 本文件
```

## 🎨 设计特点

### Android 应用
- Material 3 设计规范
- 使用 Jetpack Compose
- 支持深色模式（继承主题）
- 流畅的页面切换动画

### 网站设计
- 渐变紫色背景（#667eea → #764ba2）
- 白色卡片设计，带阴影和悬停效果
- 响应式布局，适配各种屏幕尺寸
- 清晰的排版和层次结构
- 友好的导航体验

## 📝 法律文档内容

### 隐私政策包含：
1. 信息收集
2. 信息使用
3. 信息共享
4. 信息存储
5. 用户权利
6. 儿童隐私
7. 第三方服务
8. 隐私政策的变更
9. 联系方式

### 用户协议包含：
1. 协议的接受
2. 服务说明
3. 用户账户
4. 用户行为规范
5. 知识产权
6. 隐私保护
7. 免责声明
8. 协议的修改
9. 协议的终止
10. 法律适用与争议解决
11. 其他条款
12. 联系方式

## 🔗 访问链接示例

部署后的访问链接（替换为您的实际信息）：

- 首页: `https://your-username.github.io/QMusic/`
- 隐私政策: `https://your-username.github.io/QMusic/privacy-policy.html`
- 用户协议: `https://your-username.github.io/QMusic/user-agreement.html`

## 🌐 自定义域名（可选）

如果您有自己的域名：

1. 重命名 `docs/CNAME.example` 为 `docs/CNAME`
2. 编辑文件，写入您的域名（如 `legal.qmusic.io`）
3. 在域名提供商处配置 DNS CNAME 记录
4. 在 GitHub Pages 设置中输入自定义域名

## 🔄 更新文档

要更新法律文档：

1. 编辑 `docs/` 目录下的 HTML 文件
2. 同时更新 `app/src/main/assets/` 目录下的对应文件
3. 提交并推送更改
4. GitHub Pages 会自动更新

## 📱 在应用中引用在线版本

如果需要在应用中加载在线版本：

```kotlin
// 在 PolicyViewerScreen.kt 中
webView.loadUrl("https://your-username.github.io/QMusic/privacy-policy.html")
```

优点：
- 可以随时更新，无需发布新版本应用
- 减小 APK 大小

缺点：
- 需要网络连接
- 加载速度可能较慢

## 🐛 故障排除

### Android 应用问题

**问题**: WebView 显示空白
- 检查 assets 文件是否存在
- 检查文件路径是否正确
- 查看 Logcat 错误信息

**问题**: 导航不工作
- 确保已正确导入所有组件
- 检查状态管理逻辑

### GitHub Pages 问题

**问题**: 404 错误
- 确认 Settings > Pages 配置正确
- 确认选择了 `/docs` 文件夹
- 等待几分钟让部署完成

**问题**: 样式不显示
- 检查 HTML 文件中的样式是否内联
- 清除浏览器缓存

详细故障排除请参考 `DEPLOYMENT.md`

## 📞 技术支持

- GitHub Issues: 在仓库中创建 issue
- Email: support@qmusic.io

## 📄 许可证

© 2025 QMusic. All rights reserved.

---

**完成日期**: 2025年11月13日
**版本**: 1.0

