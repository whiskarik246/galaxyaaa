package com.brinjector

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32,48,32,32); setBackgroundColor(0xFF101010.toInt()) }
        fun label(s: String) = TextView(this).apply { text=s; textSize=18f; setTextColor(0xFFFF5252.toInt()); setPadding(0,12,0,12) }
        root.addView(label("BR INJECTOR 1.0"))
        root.addView(label("Overlay / diagnostics build"))
        root.addView(label("Native: " + NativeBridge.status()))
        root.addView(label("Root: " + if (RootCheck.available()) "detected" else "not detected"))
        root.addView(Button(this).apply { text="Разрешить отображение поверх окон"; setOnClickListener { startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))) } })
        root.addView(Button(this).apply { text="Запустить плавающее меню"; setOnClickListener {
            if (Settings.canDrawOverlays(this@MainActivity)) startService(Intent(this@MainActivity, OverlayService::class.java))
            else startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
        } })
        root.addView(label("Игровое подключение доступно только через официальный SDK/API тестовой сборки."))
        setContentView(root)
    }
}
object NativeBridge { init { System.loadLibrary("brnative") }; external fun status(): String }
object RootCheck { fun available(): Boolean = listOf("/system/bin/su","/system/xbin/su","/sbin/su").any { java.io.File(it).exists() } }
