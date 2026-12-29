package com.cryptosignal.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            window.statusBarColor = Color.rgb(13, 19, 32)
            window.navigationBarColor = Color.rgb(13, 19, 32)

            val root = LinearLayout(this)
            root.orientation = LinearLayout.VERTICAL
            root.gravity = Gravity.CENTER
            root.setPadding(24, 24, 24, 24)
            root.setBackgroundColor(Color.rgb(13, 19, 32))

            val title = TextView(this)
            title.text = "CRYPTO SIGNAL PRO"
            title.textSize = 25f
            title.setTextColor(Color.rgb(0, 210, 140))
            title.gravity = Gravity.CENTER
            title.setPadding(10, 20, 10, 20)

            val message = TextView(this)
            message.text = "برنامه با موفقیت اجرا شد!"
            message.textSize = 20f
            message.setTextColor(Color.WHITE)
            message.gravity = Gravity.CENTER
            message.setPadding(10, 20, 10, 20)

            val info = TextView(this)
            info.text = "نسخه آزمایشی عیب‌یابی\nCrypto Signal Pro"
            info.textSize = 15f
            info.setTextColor(Color.LTGRAY)
            info.gravity = Gravity.CENTER
            info.setPadding(10, 20, 10, 20)

            root.addView(title)
            root.addView(message)
            root.addView(info)

            setContentView(root)

        } catch (e: Exception) {
            val error = TextView(this)
            error.text = "خطای اجرا:\n${e.javaClass.simpleName}\n${e.message}"
            error.textSize = 16f
            error.setTextColor(Color.RED)
            error.setPadding(20, 20, 20, 20)
            setContentView(error)
        }
    }
}
