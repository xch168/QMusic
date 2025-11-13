# GitHub Pages 部署指南

本文档说明如何将 QMusic 的法律文档部署到 GitHub Pages。

## 📋 前提条件

- GitHub 账户
- 已将项目推送到 GitHub 仓库

## 🚀 快速部署步骤

### 步骤 1: 推送代码到 GitHub

```bash
git add .
git commit -m "Add legal documents for GitHub Pages"
git push origin main
```

> 注意：如果您的主分支是 `master`，请将 `main` 替换为 `master`

### 步骤 2: 配置 GitHub Pages

1. 打开您的 GitHub 仓库页面
2. 点击 **Settings**（设置）标签
3. 在左侧菜单中找到 **Pages**
4. 在 **Build and deployment** 部分：
   - **Source**: 选择 `Deploy from a branch`
   - **Branch**: 选择 `main`（或 `master`）
   - **Folder**: 选择 `/docs`
5. 点击 **Save**（保存）

### 步骤 3: 等待部署完成

- GitHub 会自动开始部署过程
- 通常需要 1-3 分钟
- 部署完成后，页面顶部会显示访问链接

### 步骤 4: 访问您的网站

部署成功后，您可以通过以下 URL 访问：

```
https://<your-username>.github.io/<repository-name>/
```

例如：
- 如果您的 GitHub 用户名是 `johndoe`
- 仓库名是 `QMusic`
- 那么访问地址就是：`https://johndoe.github.io/QMusic/`

## 🔄 使用 GitHub Actions 自动部署（推荐）

项目已包含 GitHub Actions 配置文件，可以实现自动部署。

### 启用 GitHub Actions 部署

1. 打开您的 GitHub 仓库页面
2. 点击 **Settings** > **Pages**
3. 在 **Source** 部分选择：`GitHub Actions`
4. 保存设置

### 工作原理

- 每次推送到 `main` 或 `master` 分支时，GitHub Actions 会自动运行
- 自动构建并部署 `docs` 目录到 GitHub Pages
- 可以在 **Actions** 标签查看部署状态

### 手动触发部署

1. 进入仓库的 **Actions** 标签
2. 选择 **Deploy to GitHub Pages** 工作流
3. 点击 **Run workflow** 按钮
4. 选择分支并运行

## 🌐 自定义域名（可选）

如果您有自己的域名，可以配置自定义域名：

### 步骤 1: 创建 CNAME 文件

在 `docs` 目录下创建 `CNAME` 文件（已有 `CNAME.example` 模板）：

```bash
cd docs
mv CNAME.example CNAME
```

编辑 `CNAME` 文件，写入您的域名：

```
legal.qmusic.io
```

### 步骤 2: 配置 DNS

在您的域名提供商处添加 DNS 记录：

**使用子域名（推荐）：**
- 类型: `CNAME`
- 名称: `legal`（或您想要的子域名）
- 值: `<your-username>.github.io`

**使用根域名：**
- 类型: `A`
- 名称: `@`
- 值: GitHub Pages 的 IP 地址（参考 [GitHub 文档](https://docs.github.com/en/pages/configuring-a-custom-domain-for-your-github-pages-site/managing-a-custom-domain-for-your-github-pages-site)）

### 步骤 3: 在 GitHub 设置自定义域名

1. 进入 **Settings** > **Pages**
2. 在 **Custom domain** 输入框中输入您的域名
3. 点击 **Save**
4. 等待 DNS 检查完成
5. 建议启用 **Enforce HTTPS**

## 📱 在 Android 应用中引用

部署后，您可以在 Android 应用中引用这些在线文档：

```kotlin
// 在 PolicyViewerScreen.kt 中
webView.loadUrl("https://your-username.github.io/QMusic/privacy-policy.html")
```

或者继续使用本地 assets 文件（离线访问）：

```kotlin
webView.loadUrl("file:///android_asset/privacy_policy.html")
```

## 🔍 验证部署

部署完成后，检查以下页面是否正常访问：

- ✅ 首页: `https://<your-username>.github.io/<repository-name>/`
- ✅ 隐私政策: `https://<your-username>.github.io/<repository-name>/privacy-policy.html`
- ✅ 用户协议: `https://<your-username>.github.io/<repository-name>/user-agreement.html`

## 🐛 常见问题

### 问题 1: 404 错误

**原因**: 
- 分支或文件夹配置错误
- 文件路径不正确

**解决方案**:
- 确认在 Settings > Pages 中选择了正确的分支和 `/docs` 文件夹
- 确认 `docs` 目录下有 `index.html` 文件

### 问题 2: 样式或资源加载失败

**原因**: 
- 使用了绝对路径而不是相对路径

**解决方案**:
- 检查 HTML 文件中的链接是否使用相对路径
- 例如：使用 `privacy-policy.html` 而不是 `/privacy-policy.html`

### 问题 3: 部署后更新不生效

**原因**: 
- 浏览器缓存
- GitHub Pages 缓存

**解决方案**:
- 清除浏览器缓存或使用隐私模式
- 等待几分钟让 GitHub Pages 更新缓存
- 强制刷新页面（Ctrl+F5 或 Cmd+Shift+R）

### 问题 4: GitHub Actions 部署失败

**原因**: 
- 权限设置问题

**解决方案**:
1. 进入 **Settings** > **Actions** > **General**
2. 在 **Workflow permissions** 部分选择 `Read and write permissions`
3. 保存设置并重新运行工作流

## 📚 更多资源

- [GitHub Pages 官方文档](https://docs.github.com/en/pages)
- [GitHub Actions 文档](https://docs.github.com/en/actions)
- [自定义域名配置](https://docs.github.com/en/pages/configuring-a-custom-domain-for-your-github-pages-site)

## 📞 需要帮助？

如果遇到问题，可以：
- 查看 GitHub Actions 的运行日志
- 检查 GitHub Pages 的部署状态
- 参考 GitHub 官方文档

---

**祝您部署顺利！** 🎉

