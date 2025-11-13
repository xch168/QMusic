# QMusic 法律文档

这个目录包含 QMusic 应用的法律文档，可以部署到 GitHub Pages。

## 📁 文件说明

- `index.html` - 法律文档中心首页
- `privacy-policy.html` - 隐私政策
- `user-agreement.html` - 用户协议

## 🚀 部署到 GitHub Pages

### 方法一：使用 GitHub 仓库设置（推荐）

1. 将代码推送到 GitHub 仓库
2. 进入仓库的 **Settings** > **Pages**
3. 在 **Source** 部分选择：
   - Source: `Deploy from a branch`
   - Branch: `main` (或 `master`)
   - Folder: `/docs`
4. 点击 **Save**
5. 等待几分钟，GitHub Pages 会自动部署
6. 访问 `https://<username>.github.io/<repository-name>/`

### 方法二：使用 GitHub Actions（自动化）

项目已包含 GitHub Actions 工作流配置文件（`.github/workflows/pages.yml`）。

1. 将代码推送到 GitHub 仓库
2. 进入仓库的 **Settings** > **Pages**
3. 在 **Source** 部分选择：
   - Source: `GitHub Actions`
4. 推送代码到 `main` 或 `master` 分支会自动触发部署
5. 访问 `https://<username>.github.io/<repository-name>/`

## 🔗 访问链接

部署成功后，您可以通过以下链接访问：

- 首页: `https://<username>.github.io/<repository-name>/`
- 隐私政策: `https://<username>.github.io/<repository-name>/privacy-policy.html`
- 用户协议: `https://<username>.github.io/<repository-name>/user-agreement.html`

## 📝 自定义域名（可选）

如果您有自己的域名：

1. 在 `docs` 目录下创建 `CNAME` 文件
2. 在文件中写入您的域名，例如：`legal.qmusic.io`
3. 在您的域名提供商处添加 DNS 记录：
   - 类型: `CNAME`
   - 名称: `legal` (或您想要的子域名)
   - 值: `<username>.github.io`
4. 在 GitHub Pages 设置中输入自定义域名

## 🎨 特性

- ✅ 响应式设计，支持移动端和桌面端
- ✅ 现代化的 UI 设计
- ✅ 完整的中文法律文档
- ✅ 易于导航的界面
- ✅ 无需构建工具，纯静态 HTML

## 📱 在 Android 应用中使用

这些 HTML 文件也被复制到了 `app/src/main/assets/` 目录，可以在 Android 应用中通过 WebView 显示。

## 🔄 更新文档

要更新法律文档：

1. 编辑 `docs/` 目录下的 HTML 文件
2. 同时更新 `app/src/main/assets/` 目录下的对应文件（保持一致）
3. 提交并推送更改
4. GitHub Pages 会自动更新（如果使用 GitHub Actions）

## 📄 许可证

© 2025 QMusic. All rights reserved.

