# 🚀 快速开始指南

本指南将帮助您在 5 分钟内将 QMusic 的法律文档部署到 GitHub Pages。

## 📋 前提条件

- ✅ 已安装 Git
- ✅ 拥有 GitHub 账户
- ✅ 已将项目推送到 GitHub 仓库

## ⚡ 3 步快速部署

### 步骤 1: 验证文件 (30 秒)

运行验证脚本确保所有文件都已正确创建：

```bash
./verify-setup.sh
```

如果看到 "🎉 所有检查都通过！"，继续下一步。

### 步骤 2: 推送到 GitHub (1 分钟)

```bash
# 添加所有文件
git add .

# 提交更改
git commit -m "Add privacy policy and user agreement for GitHub Pages"

# 推送到 GitHub
git push origin main
```

> 💡 如果您的主分支是 `master`，请将 `main` 替换为 `master`

### 步骤 3: 配置 GitHub Pages (2 分钟)

1. 打开您的 GitHub 仓库页面
2. 点击 **Settings**（设置）
3. 在左侧菜单找到 **Pages**
4. 在 **Build and deployment** 部分：
   - **Source**: 选择 `Deploy from a branch`
   - **Branch**: 选择 `main` (或 `master`)
   - **Folder**: 选择 `/docs`
5. 点击 **Save**

### 🎉 完成！

等待 1-3 分钟，您的网站就会上线！

访问地址：
```
https://<your-username>.github.io/<repository-name>/
```

例如：
- 用户名: `johndoe`
- 仓库名: `QMusic`
- 访问地址: `https://johndoe.github.io/QMusic/`

## 🔍 验证部署

访问以下页面确认部署成功：

- ✅ 首页: `https://<your-username>.github.io/<repository-name>/`
- ✅ 隐私政策: `https://<your-username>.github.io/<repository-name>/privacy-policy.html`
- ✅ 用户协议: `https://<your-username>.github.io/<repository-name>/user-agreement.html`

## 🖥️ 本地预览（可选）

在推送到 GitHub 之前，您可以在本地预览网站：

```bash
cd docs
./preview.sh
```

然后在浏览器中访问 `http://localhost:8000`

## 🔄 使用 GitHub Actions（推荐）

如果您想要自动化部署：

### 1. 启用 GitHub Actions

1. 进入仓库 **Settings** > **Pages**
2. **Source**: 选择 `GitHub Actions`

### 2. 配置权限

1. 进入 **Settings** > **Actions** > **General**
2. **Workflow permissions**: 选择 `Read and write permissions`
3. 点击 **Save**

### 3. 触发部署

推送代码会自动触发部署：

```bash
git push origin main
```

查看部署状态：
1. 进入仓库的 **Actions** 标签
2. 查看 "Deploy to GitHub Pages" 工作流
3. 等待绿色 ✅ 表示部署成功

## 📱 在 Android 应用中测试

1. 在 Android Studio 中打开项目
2. 运行应用
3. 点击底部导航栏的"我的"
4. 点击"隐私政策"或"用户协议"
5. 确认内容正确显示

## 🐛 遇到问题？

### 问题 1: 404 错误

**解决方案**:
- 确认 Settings > Pages 配置正确
- 确认选择了 `/docs` 文件夹
- 等待几分钟让部署完成

### 问题 2: 样式不显示

**解决方案**:
- 清除浏览器缓存
- 使用隐私模式测试
- 强制刷新 (Ctrl+F5 或 Cmd+Shift+R)

### 问题 3: GitHub Actions 失败

**解决方案**:
- 检查 Actions 权限设置
- 查看工作流日志
- 确认 YAML 文件格式正确

## 📚 更多帮助

- 📖 [详细部署指南](DEPLOYMENT.md)
- ✅ [部署检查清单](DEPLOYMENT_CHECKLIST.md)
- 📝 [法律文档总结](LEGAL_DOCS_SUMMARY.md)
- 🏠 [项目 README](README.md)

## 🎯 下一步

部署成功后，您可以：

1. **自定义域名**
   - 参考 [DEPLOYMENT.md](DEPLOYMENT.md) 中的自定义域名部分
   - 使用 `docs/CNAME.example` 作为模板

2. **更新内容**
   - 编辑 `docs/` 目录下的 HTML 文件
   - 推送更改会自动更新网站

3. **分享链接**
   - 在应用商店描述中添加链接
   - 在应用的"关于"页面添加链接
   - 在社交媒体上分享

## 💡 提示

- 🔒 建议启用 HTTPS（在 GitHub Pages 设置中）
- 📊 可以使用 Google Analytics 跟踪访问量
- 🎨 可以自定义 HTML 文件的样式和内容
- 🔄 记得同时更新 `app/src/main/assets/` 中的文件

## 📞 需要帮助？

如果遇到问题：
1. 查看 [DEPLOYMENT.md](DEPLOYMENT.md) 获取详细说明
2. 检查 GitHub Actions 日志
3. 在 GitHub 仓库创建 Issue

---

**祝您部署顺利！** 🎊

如果部署成功，别忘了：
- ⭐ 给项目加星
- 📢 分享给朋友
- 💬 提供反馈

