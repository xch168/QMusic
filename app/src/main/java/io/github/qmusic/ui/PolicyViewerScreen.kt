package io.github.qmusic.ui

import android.webkit.WebView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

/**
 * 政策查看器屏幕
 * 用于显示隐私政策和用户协议的 HTML 内容
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PolicyViewerScreen(
    title: String,
    assetFileName: String,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        AndroidView(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            factory = { context ->
                WebView(context).apply {
                    settings.apply {
                        // 启用 JavaScript（如果需要）
                        javaScriptEnabled = false
                        // 支持缩放
                        setSupportZoom(true)
                        builtInZoomControls = true
                        displayZoomControls = false
                        // 自适应屏幕
                        useWideViewPort = true
                        loadWithOverviewMode = true
                    }
                    // 加载 assets 目录下的 HTML 文件
                    loadUrl("file:///android_asset/$assetFileName")
                }
            }
        )
    }
}

