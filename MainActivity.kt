package com.ahmad.calculator

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.view.WindowManager

class MainActivity : Activity() {
    private lateinit var calculatorView: WebView

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)

        calculatorView = WebView(this)
        calculatorView.settings.javaScriptEnabled = true
        calculatorView.settings.domStorageEnabled = false
        calculatorView.settings.allowFileAccess = true
        calculatorView.settings.allowContentAccess = false
        calculatorView.settings.javaScriptCanOpenWindowsAutomatically = false
        calculatorView.webViewClient = WebViewClient()
        calculatorView.webChromeClient = WebChromeClient()
        calculatorView.isVerticalScrollBarEnabled = false
        calculatorView.isHorizontalScrollBarEnabled = false
        setContentView(calculatorView)
        calculatorView.loadUrl("file:///android_asset/index.html")
    }

    @Deprecated("Deprecated in Android API, retained for compatibility")
    override fun onBackPressed() {
        if (::calculatorView.isInitialized && calculatorView.canGoBack()) {
            calculatorView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::calculatorView.isInitialized) calculatorView.destroy()
        super.onDestroy()
    }
}
