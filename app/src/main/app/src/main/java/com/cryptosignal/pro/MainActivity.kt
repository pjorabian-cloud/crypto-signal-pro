package com.cryptosignal.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Button
import java.io.File

class MainActivity : Activity() {

    private lateinit var crashFile: File

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        crashFile = File(filesDir, "crash_log.txt")

        // ذخیره خطاهای پیش‌بینی‌نشده
        val oldHandler = Thread.getDefaultUncaughtExceptionHandler()

        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                crashFile.writeText(
                    "THREAD: ${thread.name}\n\n" +
                    android.util.Log.getStackTraceString(error)
                )
            } catch (_: Exception) {
            }

            oldHandler?.uncaughtException(thread, error)
        }

        showScreen()
    }

    private fun showScreen() {
        window.statusBarColor = Color.rgb(13, 19, 32)
        window.navigationBarColor = Color.rgb(13, 19, 32)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(24, 30, 24, 30)
        root.setBackgroundColor(Color.rgb(13, 19, 32))

        val title = TextView(this)
        title.text = "CRYPTO SIGNAL PRO"
        title.textSize = 25f
        title.setTextColor(Color.rgb(0, 220, 150))
        title.gravity = Gravity.CENTER
        root.addView(title)

        val message = TextView(this)
        message.text = "\nمحیط عیب‌یابی برنامه فعال است."
        message.textSize = 18f
        message.setTextColor(Color.WHITE)
        message.gravity = Gravity.CENTER
        root.addView(message)

        val details = TextView(this)
        details.setTextColor(Color.WHITE)
        details.textSize = 13f
        details.setPadding(8, 25, 8, 25)

        if (crashFile.exists()) {
            details.text =
                "خطای ثبت‌شده از اجرای قبلی:\n\n" +
                crashFile.readText()
        } else {
            details.text =
                "هنوز خطای قبلی ثبت نشده است.\n\n" +
                "اگر برنامه دوباره بسته شود، در اجرای بعدی " +
                "جزئیات خطا اینجا نمایش داده می‌شود."
        }

        val scroll = ScrollView(this)
        scroll.addView(details)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        val clearButton = Button(this)
        clearButton.text = "پاک کردن گزارش خطا"
        clearButton.setOnClickListener {
            if (crashFile.exists()) crashFile.delete()
            details.text = "گزارش خطا پاک شد."
        }
        root.addView(clearButton)

        setContentView(root)
    }
}
