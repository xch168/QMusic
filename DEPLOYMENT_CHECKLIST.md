# GitHub Pages 部署检查清单

使用此检查清单确保成功部署到 GitHub Pages。

## 📋 部署前检查

### 1. 文件完整性检查

- [ ] `docs/index.html` 存在
- [ ] `docs/privacy-policy.html` 存在
- [ ] `docs/user-agreement.html` 存在
- [ ] `docs/README.md` 存在
- [ ] `.github/workflows/pages.yml` 存在（如果使用 GitHub Actions）

### 2. 内容检查

- [ ] 所有 HTML 文件可以在浏览器中正常打开
- [ ] 链接都是相对路径（不是绝对路径）
- [ ] 所有页面的返回链接指向 `index.html`
- [ ] 联系信息已更新为实际信息
- [ ] 日期已更新

### 3. 本地测试

```bash
cd docs
./preview.sh
# 或
python3 -m http.server 8000
```

- [ ] 访问 http://localhost:8000 首页正常显示
- [ ] 点击"隐私政策"卡片可以正常跳转
- [ ] 点击"用户协议"卡片可以正常跳转
- [ ] 在政策页面点击"返回首页"可以返回
- [ ] 移动端视图正常（使用浏览器开发者工具测试）

## 🚀 部署步骤

### 方法 A: 使用分支部署（简单）

- [ ] **步骤 1**: 推送代码到 GitHub
  ```bash
  git add .
  git commit -m "Add legal documents for GitHub Pages"
  git push origin main
  ```

- [ ] **步骤 2**: 配置 GitHub Pages
  - 进入仓库 **Settings** > **Pages**
  - Source: `Deploy from a branch`
  - Branch: `main` (或 `master`)
  - Folder: `/docs`
  - 点击 **Save**

- [ ] **步骤 3**: 等待部署
  - 等待 1-3 分钟
  - 刷新页面查看部署状态
  - 记录显示的 URL

### 方法 B: 使用 GitHub Actions（推荐）

- [ ] **步骤 1**: 推送代码到 GitHub
  ```bash
  git add .
  git commit -m "Add legal documents with GitHub Actions"
  git push origin main
  ```

- [ ] **步骤 2**: 配置 GitHub Pages
  - 进入仓库 **Settings** > **Pages**
  - Source: `GitHub Actions`

- [ ] **步骤 3**: 配置 Actions 权限
  - 进入 **Settings** > **Actions** > **General**
  - Workflow permissions: 选择 `Read and write permissions`
  - 保存设置

- [ ] **步骤 4**: 触发部署
  - 推送代码会自动触发
  - 或在 **Actions** 标签手动运行工作流

- [ ] **步骤 5**: 检查部署状态
  - 进入 **Actions** 标签
  - 查看 "Deploy to GitHub Pages" 工作流
  - 确认状态为绿色 ✅

## ✅ 部署后验证

### 1. 访问测试

记录您的 GitHub Pages URL:
```
https://<your-username>.github.io/<repository-name>/
```

- [ ] 访问首页，确认正常显示
- [ ] 点击"隐私政策"卡片，确认跳转正常
- [ ] 点击"用户协议"卡片，确认跳转正常
- [ ] 点击"返回首页"链接，确认返回正常
- [ ] 测试页脚的所有链接

### 2. 响应式测试

- [ ] 在桌面浏览器中测试
- [ ] 在移动浏览器中测试（或使用开发者工具）
- [ ] 在平板设备上测试（可选）

### 3. 跨浏览器测试

- [ ] Chrome/Edge
- [ ] Firefox
- [ ] Safari（如果可用）

### 4. 性能检查

- [ ] 页面加载速度快（< 3 秒）
- [ ] 没有控制台错误
- [ ] 样式正确显示
- [ ] 字体清晰可读

## 🌐 自定义域名（可选）

如果要使用自定义域名：

- [ ] **步骤 1**: 准备域名
  - 确认您拥有域名
  - 决定使用子域名（如 legal.qmusic.io）还是根域名

- [ ] **步骤 2**: 创建 CNAME 文件
  ```bash
  cd docs
  mv CNAME.example CNAME
  # 编辑 CNAME 文件，写入您的域名
  ```

- [ ] **步骤 3**: 配置 DNS
  - 登录域名提供商控制台
  - 添加 CNAME 记录（子域名）或 A 记录（根域名）
  - 等待 DNS 传播（可能需要几小时）

- [ ] **步骤 4**: 在 GitHub 配置
  - 进入 **Settings** > **Pages**
  - 在 **Custom domain** 输入您的域名
  - 点击 **Save**
  - 等待 DNS 检查通过

- [ ] **步骤 5**: 启用 HTTPS
  - 勾选 **Enforce HTTPS**
  - 等待证书颁发（可能需要几分钟）

- [ ] **步骤 6**: 验证自定义域名
  - 访问您的自定义域名
  - 确认正常显示
  - 确认 HTTPS 正常工作

## 📱 Android 应用集成

- [ ] 确认 `app/src/main/assets/` 目录下有 HTML 文件
- [ ] 在应用中测试隐私政策显示
- [ ] 在应用中测试用户协议显示
- [ ] 测试返回按钮功能
- [ ] 测试在不同 Android 版本上的兼容性

## 🔄 更新流程

当需要更新法律文档时：

- [ ] 编辑 `docs/` 目录下的 HTML 文件
- [ ] 同时更新 `app/src/main/assets/` 目录下的文件
- [ ] 更新"最后更新日期"
- [ ] 本地测试更改
- [ ] 提交并推送到 GitHub
- [ ] 验证 GitHub Pages 自动更新
- [ ] 发布新版本 Android 应用（如果需要）

## 🐛 常见问题检查

如果遇到问题，检查以下项目：

### 404 错误
- [ ] 确认 Settings > Pages 配置正确
- [ ] 确认选择了正确的分支和文件夹
- [ ] 确认 `docs/index.html` 文件存在
- [ ] 等待几分钟让部署完成

### 样式问题
- [ ] 检查 HTML 文件中的 CSS 是否内联
- [ ] 清除浏览器缓存
- [ ] 使用隐私模式测试

### GitHub Actions 失败
- [ ] 检查 Actions 权限设置
- [ ] 查看工作流日志
- [ ] 确认 YAML 文件格式正确

### 自定义域名问题
- [ ] 检查 DNS 配置
- [ ] 使用 DNS 检查工具验证
- [ ] 等待 DNS 传播完成
- [ ] 检查 CNAME 文件内容

## 📊 部署信息记录

完成部署后，记录以下信息：

```
部署日期: _______________
GitHub Pages URL: _______________
自定义域名（如有）: _______________
部署方法: [ ] 分支部署  [ ] GitHub Actions
部署状态: [ ] 成功  [ ] 失败
备注: _______________
```

## 🎉 完成！

- [ ] 所有检查项都已完成
- [ ] 网站可以正常访问
- [ ] 已记录部署信息
- [ ] 已通知团队成员

---

**祝贺您成功部署 GitHub Pages！** 🎊

如有问题，请参考 `DEPLOYMENT.md` 获取详细帮助。

