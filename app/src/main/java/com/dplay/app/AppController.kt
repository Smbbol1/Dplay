package com.dplay.app
import android.app.Application; import android.content.Intent; import android.util.Log; import java.io.PrintWriter; import java.io.StringWriter
class AppController : Application() {
    override fun onCreate() {
        super.onCreate()
        val prev = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { t, e ->
            try {
                val sw = StringWriter(); e.printStackTrace(PrintWriter(sw))
                val i = Intent(this, CrashActivity::class.java).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK); putExtra("ERR", sw.toString()) }
                startActivity(i)
            } catch (_: Exception) { prev?.uncaughtException(t, e) }
            android.os.Process.killProcess(android.os.Process.myPid())
        }
    }
}