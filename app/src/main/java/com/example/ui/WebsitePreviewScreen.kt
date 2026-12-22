package com.example.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.viewinterop.AndroidView

private const val LOCAL_SITE_URL = "file:///android_asset/index.html"
private const val LOCAL_ASSET_PREFIX = "file:///android_asset/"

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebsitePreviewScreen() {
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    BackHandler(enabled = webViewRef?.canGoBack() == true) {
        webViewRef?.goBack()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        AndroidView(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("website_preview_webview"),
            factory = { context ->
                WebView(context).apply {
                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        allowFileAccess = false
                        allowContentAccess = false
                        @Suppress("DEPRECATION")
                        allowFileAccessFromFileURLs = false
                        @Suppress("DEPRECATION")
                        allowUniversalAccessFromFileURLs = false
                        mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                        builtInZoomControls = false
                        displayZoomControls = false
                        loadWithOverviewMode = true
                        useWideViewPort = true
                    }

                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val uri = request?.url ?: return true
                            val rawUrl = uri.toString()

                            // Allow only bundled website assets inside the WebView
                            if (rawUrl.startsWith(LOCAL_ASSET_PREFIX)) {
                                return false
                            }

                            val scheme = uri.scheme?.lowercase().orEmpty()
                            if (scheme in setOf("https", "http", "tel", "mailto", "geo")) {
                                runCatching {
                                    val action = when (scheme) {
                                        "tel" -> Intent.ACTION_DIAL
                                        "mailto" -> Intent.ACTION_SENDTO
                                        else -> Intent.ACTION_VIEW
                                    }
                                    val intent = Intent(action, uri).apply {
                                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    }
                                    context.startActivity(intent)
                                }
                            }
                            // Block all other schemes (javascript:, content:, non-asset file://, etc.)
                            return true
                        }
                    }

                    loadUrl(LOCAL_SITE_URL)
                    webViewRef = this
                }
            },
            update = { webView ->
                webViewRef = webView
            },
            onRelease = { webView ->
                webView.stopLoading()
                webView.destroy()
                webViewRef = null
            }
        )
    }
}
