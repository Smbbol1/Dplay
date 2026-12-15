package com.dplay.app
import android.annotation.SuppressLint; import android.content.ClipData; import android.content.ClipboardManager; import android.content.pm.ActivityInfo; import android.graphics.Bitmap; import android.graphics.drawable.GradientDrawable; import android.os.Bundle; import android.view.*; import android.view.inputmethod.EditorInfo; import android.webkit.*; import android.widget.*; import androidx.activity.OnBackPressedCallback; import androidx.appcompat.app.AppCompatActivity; import androidx.core.view.ViewCompat; import androidx.core.view.WindowInsetsCompat
class MainActivity : AppCompatActivity() {
    private lateinit var web: WebView; private lateinit var urlBox: EditText; private lateinit var shieldTxt: TextView; private lateinit var bar: ProgressBar
    private var customView: View? = null; private var customCallback: WebChromeClient.CustomViewCallback? = null; private lateinit var fullContainer: FrameLayout; private lateinit var mainCol: LinearLayout; private lateinit var mainCol: LinearLayout; private lateinit var mainCol: LinearLayout; private lateinit var mainCol: LinearLayout
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val root = FrameLayout(this).apply { setBackgroundColor(0xFF000000.toInt()) }
        mainCol = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        ViewCompat.setOnApplyWindowInsetsListener(mainCol) { v, ins -> val s = ins.getInsets(WindowInsetsCompat.Type.systemBars()); v.setPadding(s.left, s.top, s.right, s.bottom); ins }
        val topBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; setBackgroundColor(0xFF0A0C10.toInt()); setPadding(18,14,18,14) }
        val pill = GradientDrawable().apply { setColor(0xFF161B24.toInt()); cornerRadius = 48f; setStroke(2, 0xFF252D3D.toInt()) }
        urlBox = EditText(this).apply { hint = "Buscar en Google o pegar URL..."; setHintTextColor(0xFF7A8599.toInt()); setTextColor(0xFFFFFFFF.toInt()); textSize = 14f; isSingleLine = true; imeOptions = EditorInfo.IME_ACTION_GO; background = pill; setPadding(32,16,32,16); layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f) }
        shieldTxt = TextView(this).apply { text = "🛡0"; textSize = 12f; setTextColor(0xFF00E5FF.toInt()); setPadding(18,10,12,10) }
        val btnClear = TextView(this).apply { text = "✕"; textSize = 15f; setTextColor(0xFF8A94A6.toInt()); setPadding(12,10,12,10); setOnClickListener { urlBox.setText(""); urlBox.requestFocus() } }
        topBar.addView(urlBox); topBar.addView(btnClear); topBar.addView(shieldTxt)
        bar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply { max = 100; visibility = View.GONE; layoutParams = LinearLayout.LayoutParams(-1, 5) }
        web = WebView(this).apply { layoutParams = LinearLayout.LayoutParams(-1, 0, 1f); setBackgroundColor(0xFF000000.toInt()) }
        val botBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER; setBackgroundColor(0xFF0A0C10.toInt()); setPadding(0,8,0,8) }
        fun navBtn(t: String, act: () -> Unit) = TextView(this).apply { text = t; textSize = 18f; gravity = Gravity.CENTER; setTextColor(0xFFD0D7E5.toInt()); layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f); setPadding(0,10,0,10); setOnClickListener { act() } }
        botBar.addView(navBtn("◀") { if (web.canGoBack()) web.goBack() })
        botBar.addView(navBtn("▶") { if (web.canGoForward()) web.goForward() })
        botBar.addView(navBtn("⌂") { loadHome() })
        botBar.addView(navBtn("↻") { web.reload() })
        botBar.addView(navBtn("📋") { val u = web.url ?: ""; if (u.startsWith("http") && !u.contains("dplay.local")) { (getSystemService(CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(ClipData.newPlainText("url", u)); Toast.makeText(this, "Enlace copiado", Toast.LENGTH_SHORT).show() } })
        mainCol.addView(topBar); mainCol.addView(bar); mainCol.addView(web); mainCol.addView(botBar)
        fullContainer = FrameLayout(this).apply { setBackgroundColor(0xFF000000.toInt()); visibility = View.GONE }
        root.addView(mainCol); root.addView(fullContainer); setContentView(root)
        setupWeb(); loadHome()
        urlBox.setOnEditorActionListener { _, id, _ -> if (id == EditorInfo.IME_ACTION_GO) { go(urlBox.text.toString()); true } else false }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (customView != null) { web.webChromeClient?.onHideCustomView(); return }
                if (web.canGoBack()) web.goBack() else finish()
            }
        })
    }
    private fun loadHome() { urlBox.setText(""); web.loadDataWithBaseURL("https://dplay.local", HomePage.html, "text/html", "utf-8", null) }
    private fun go(raw: String) {
        val q = raw.trim(); if (q.isEmpty()) return
        val target = when { q.startsWith("http://") || q.startsWith("https://") -> q; q.contains(".") && !q.contains(" ") -> "https://$q"; else -> "https://google.com" + java.net.URLEncoder.encode(q, "UTF-8") }
        web.loadUrl(target)
    }
    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWeb() {
        web.settings.apply { javaScriptEnabled = true; domStorageEnabled = true; mediaPlaybackRequiresUserGesture = false; setSupportMultipleWindows(false); javaScriptCanOpenWindowsAutomatically = false; useWideViewPort = true; loadWithOverviewMode = true; builtInZoomControls = true; displayZoomControls = false; userAgentString = userAgentString.replace("; wv", "") }
        web.webViewClient = object : WebViewClient() {
            override fun shouldInterceptRequest(v: WebView?, r: WebResourceRequest?): WebResourceResponse? {
                val u = r?.url?.toString() ?: return null
                if (AdBlocker.isAd(u)) { runOnUiThread { shieldTxt.text = "🛡" + AdBlocker.blockedCount }; return AdBlocker.emptyResponse() }
                return null
            }
            override fun shouldOverrideUrlLoading(v: WebView?, r: WebResourceRequest?): Boolean {
                val u = r?.url?.toString() ?: return false
                if (AdBlocker.isAd(u)) { shieldTxt.text = "🛡" + AdBlocker.blockedCount; return true }
                if (!u.startsWith("http://") && !u.startsWith("https://")) return true
                return false
            }
            override fun onPageStarted(v: WebView?, u: String?, f: Bitmap?) { if (u != null && !u.startsWith("https://dplay.local")) urlBox.setText(u) }
            override fun onPageFinished(v: WebView?, u: String?) {
                v?.evaluateJavascript("(function(){window.open=function(){return null;};document.querySelectorAll([id*="ad-"],[class*="ad-"],[id*="popup"],[class*="popup"],iframe[src*="ads"]).forEach(e=>e.remove());})();", null)
            }
        }
        web.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(v: WebView?, p: Int) { bar.visibility = if (p < 100) View.VISIBLE else View.GONE; bar.progress = p }
            override fun onShowCustomView(view: View?, cb: CustomViewCallback?) {
                if (customView != null) { cb?.onCustomViewHidden(); return }
                customView = view; customCallback = cb; mainCol.visibility = View.GONE
                fullContainer.removeAllViews(); fullContainer.addView(view, FrameLayout.LayoutParams(-1, -1))
                fullContainer.visibility = View.VISIBLE; fullContainer.bringToFront()
                window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)
                requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
            }
            override fun onHideCustomView() {
                fullContainer.removeAllViews(); fullContainer.visibility = View.GONE; mainCol.visibility = View.VISIBLE
                customView = null; customCallback?.onCustomViewHidden()
                window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                @Suppress("DEPRECATION")
                window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
                requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            }
        }
    }
}