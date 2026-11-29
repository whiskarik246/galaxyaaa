package com.brinjector

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var panel: LinearLayout? = null
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (panel != null) return START_NOT_STICKY
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding(18,14,18,14); setBackgroundColor(0xEE171717.toInt())
            addView(TextView(this@OverlayService).apply { text="BR INJECTOR 1.0  •  ⋮"; textSize=17f; setTextColor(0xFFFF5252.toInt()) })
        }
        val state = TextView(this).apply { text="Диагностика готова"; setTextColor(-1); setPadding(0,8,0,8) }
        box.addView(state)
        listOf("Player diagnostics","Vehicle diagnostics","World coordinates","Automation test").forEach { name ->
            box.addView(Button(this).apply { text=name; setOnClickListener { state.text="$name: локальный режим тестирования" } })
        }
        box.addView(Button(this).apply { text="Закрыть"; setOnClickListener { stopSelf() } })
        val type = if (android.os.Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams( WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN, PixelFormat.TRANSLUCENT)
        params.gravity = Gravity.TOP or Gravity.END; params.x=20; params.y=120
        wm.addView(box, params); panel=box
        return START_NOT_STICKY
    }
    override fun onDestroy() { panel?.let { wm.removeView(it) }; panel=null; super.onDestroy() }
}
