package it.gestioneutenze.app

import android.app.Activity
import android.os.Bundle
import android.webkit.*
import android.content.Intent
import android.print.PrintAttributes
import android.print.PrintManager
import android.content.Context
import android.net.Uri
import android.widget.Toast

class MainActivity : Activity() {
 private lateinit var web: WebView
 private var fileCallback: ValueCallback<Array<Uri>>? = null
 private val chooserCode = 1407
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  web = WebView(this)
  web.settings.javaScriptEnabled = true
  web.settings.domStorageEnabled = true
  web.settings.allowFileAccess = true
  web.settings.allowContentAccess = true
  web.webViewClient = WebViewClient()
  web.webChromeClient = object : WebChromeClient() {
   override fun onShowFileChooser(view: WebView?, callback: ValueCallback<Array<Uri>>?, params: FileChooserParams?): Boolean {
    fileCallback?.onReceiveValue(null)
    fileCallback = callback
    return try { startActivityForResult(params?.createIntent() ?: Intent(Intent.ACTION_GET_CONTENT).apply { type="*/*"; addCategory(Intent.CATEGORY_OPENABLE) }, chooserCode); true }
    catch (e: Exception) { fileCallback = null; Toast.makeText(this@MainActivity,"Impossibile aprire il file",Toast.LENGTH_SHORT).show(); false }
   }
  }
  web.addJavascriptInterface(object {
   @JavascriptInterface fun printPdf() { runOnUiThread {
    val pm = getSystemService(Context.PRINT_SERVICE) as PrintManager
    pm.print("Rendiconto utenze", web.createPrintDocumentAdapter("Rendiconto utenze"), PrintAttributes.Builder().build())
   } }
  }, "AndroidApp")
  setContentView(web)
  web.loadUrl("file:///android_asset/index.html")
 }
 @Deprecated("Legacy file chooser result")
 override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
  super.onActivityResult(requestCode, resultCode, data)
  if(requestCode == chooserCode) {
   fileCallback?.onReceiveValue(if(resultCode == RESULT_OK) WebChromeClient.FileChooserParams.parseResult(resultCode,data) else null)
   fileCallback = null
  }
 }
 override fun onBackPressed() { if(web.canGoBack()) web.goBack() else super.onBackPressed() }
}
