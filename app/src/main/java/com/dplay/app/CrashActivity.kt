package com.dplay.app
import android.content.*; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity
class CrashActivity : AppCompatActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b); val err = intent.getStringExtra("ERR") ?: "Error desconocido"
        val tv = TextView(this).apply { text = "DPLAY CRASH REPORT:\n\n" + err; setTextColor(0xFF00E5FF.toInt()); textSize = 12f; setPadding(24,24,24,24) }
        val btn = Button(this).apply { text = "COPIAR REPORTE"; setOnClickListener { (getSystemService(CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(ClipData.newPlainText("err", err)); Toast.makeText(this@CrashActivity,"Copiado",Toast.LENGTH_SHORT).show() } }
        setContentView(LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(0xFF000000.toInt()); addView(btn); addView(ScrollView(this@CrashActivity).apply { addView(tv) }) })
    }
}