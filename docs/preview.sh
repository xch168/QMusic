#!/bin/bash

# 本地预览 GitHub Pages 网站的脚本

echo "🚀 启动本地预览服务器..."
echo ""
echo "📝 提示："
echo "  - 访问 http://localhost:8000 查看网站"
echo "  - 按 Ctrl+C 停止服务器"
echo ""

# 检查是否安装了 Python
if command -v python3 &> /dev/null; then
    echo "✅ 使用 Python 3 启动服务器"
    cd "$(dirname "$0")"
    python3 -m http.server 8000
elif command -v python &> /dev/null; then
    echo "✅ 使用 Python 启动服务器"
    cd "$(dirname "$0")"
    python -m SimpleHTTPServer 8000
else
    echo "❌ 错误: 未找到 Python"
    echo "请安装 Python 或使用其他 HTTP 服务器"
    exit 1
fi

