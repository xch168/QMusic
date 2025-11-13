#!/bin/bash

# 验证 QMusic 法律文档设置的脚本

echo "🔍 验证 QMusic 法律文档设置..."
echo ""

# 颜色定义
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 计数器
total=0
passed=0
failed=0

# 检查文件函数
check_file() {
    local file=$1
    local description=$2
    total=$((total + 1))
    
    if [ -f "$file" ]; then
        echo -e "${GREEN}✓${NC} $description"
        passed=$((passed + 1))
        return 0
    else
        echo -e "${RED}✗${NC} $description (文件不存在: $file)"
        failed=$((failed + 1))
        return 1
    fi
}

# 检查目录函数
check_dir() {
    local dir=$1
    local description=$2
    total=$((total + 1))
    
    if [ -d "$dir" ]; then
        echo -e "${GREEN}✓${NC} $description"
        passed=$((passed + 1))
        return 0
    else
        echo -e "${RED}✗${NC} $description (目录不存在: $dir)"
        failed=$((failed + 1))
        return 1
    fi
}

echo "📱 检查 Android 应用文件..."
echo "================================"

# Android 应用文件
check_dir "app/src/main/assets" "Assets 目录"
check_file "app/src/main/assets/privacy_policy.html" "隐私政策 (应用内)"
check_file "app/src/main/assets/user_agreement.html" "用户协议 (应用内)"
check_file "app/src/main/java/io/github/qmusic/ui/PolicyViewerScreen.kt" "政策查看器组件"
check_file "app/src/main/java/io/github/qmusic/ui/ProfileScreen.kt" "Profile 页面"
check_file "app/src/main/java/io/github/qmusic/MainActivity.kt" "MainActivity (已更新)"
check_file "app/src/main/res/values/strings.xml" "字符串资源 (已更新)"

echo ""
echo "🌐 检查 GitHub Pages 文件..."
echo "================================"

# GitHub Pages 文件
check_dir "docs" "docs 目录"
check_file "docs/index.html" "网站首页"
check_file "docs/privacy-policy.html" "隐私政策 (网页版)"
check_file "docs/user-agreement.html" "用户协议 (网页版)"
check_file "docs/README.md" "docs README"
check_file "docs/CNAME.example" "CNAME 示例文件"
check_file "docs/preview.sh" "本地预览脚本"

echo ""
echo "⚙️ 检查配置文件..."
echo "================================"

# 配置文件
check_dir ".github/workflows" "GitHub Actions 目录"
check_file ".github/workflows/pages.yml" "GitHub Actions 配置"

echo ""
echo "📚 检查文档文件..."
echo "================================"

# 文档文件
check_file "README.md" "项目 README"
check_file "DEPLOYMENT.md" "部署指南"
check_file "DEPLOYMENT_CHECKLIST.md" "部署检查清单"
check_file "LEGAL_DOCS_SUMMARY.md" "法律文档总结"

echo ""
echo "🔍 检查文件内容..."
echo "================================"

# 检查 HTML 文件是否包含必要内容
if [ -f "docs/index.html" ]; then
    if grep -q "QMusic" "docs/index.html" && grep -q "隐私政策" "docs/index.html"; then
        echo -e "${GREEN}✓${NC} index.html 包含必要内容"
        passed=$((passed + 1))
    else
        echo -e "${RED}✗${NC} index.html 内容不完整"
        failed=$((failed + 1))
    fi
    total=$((total + 1))
fi

if [ -f "docs/privacy-policy.html" ]; then
    if grep -q "隐私政策" "docs/privacy-policy.html" && grep -q "信息收集" "docs/privacy-policy.html"; then
        echo -e "${GREEN}✓${NC} privacy-policy.html 包含必要内容"
        passed=$((passed + 1))
    else
        echo -e "${RED}✗${NC} privacy-policy.html 内容不完整"
        failed=$((failed + 1))
    fi
    total=$((total + 1))
fi

if [ -f "docs/user-agreement.html" ]; then
    if grep -q "用户协议" "docs/user-agreement.html" && grep -q "服务说明" "docs/user-agreement.html"; then
        echo -e "${GREEN}✓${NC} user-agreement.html 包含必要内容"
        passed=$((passed + 1))
    else
        echo -e "${RED}✗${NC} user-agreement.html 内容不完整"
        failed=$((failed + 1))
    fi
    total=$((total + 1))
fi

echo ""
echo "📊 验证结果"
echo "================================"
echo -e "总计: $total 项检查"
echo -e "${GREEN}通过: $passed${NC}"
echo -e "${RED}失败: $failed${NC}"
echo ""

if [ $failed -eq 0 ]; then
    echo -e "${GREEN}🎉 所有检查都通过！${NC}"
    echo ""
    echo "✅ 下一步："
    echo "  1. 本地预览网站: cd docs && ./preview.sh"
    echo "  2. 推送到 GitHub: git add . && git commit -m 'Add legal documents' && git push"
    echo "  3. 配置 GitHub Pages: Settings > Pages > Source: /docs"
    echo "  4. 查看部署指南: cat DEPLOYMENT.md"
    echo ""
    exit 0
else
    echo -e "${RED}❌ 有 $failed 项检查失败${NC}"
    echo ""
    echo "请检查上述失败的项目并修复问题。"
    echo ""
    exit 1
fi

