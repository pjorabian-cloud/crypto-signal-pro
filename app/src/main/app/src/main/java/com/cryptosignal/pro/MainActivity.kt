
package com.cryptosignal.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 19, 32)
    private val panel = Color.rgb(25, 34, 51)
    private val green = Color.rgb(0, 210, 140)
    private val white = Color.WHITE
    private val gray = Color.rgb(160, 173, 190)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
            setPadding(18.dp(), 18.dp(), 18.dp(), 12.dp())
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
        }

        content.addView(text("CRYPTO SIGNAL PRO", 25, green, true))
        content.addView(text("تحلیل هوشمند بازار ارز دیجیتال", 14, gray))
        content.addView(space(22))

        content.addView(card(
            "موجودی حساب آزمایشی",
            "1,000,000 USDT",
            "حساب دمو | بدون پول واقعی"
        ))

        content.addView(space(18))
        content.addView(text("بازه زمانی تحلیل", 18, white, true))
        content.addView(space(8))
        content.addView(card("5 MIN  |  30 MIN  |  4 HOUR", "انتخاب بازه زمانی", ""))

        content.addView(space(18))
        content.addView(text("سطح ریسک", 18, white, true))
        content.addView(space(8))
        content.addView(card("کم  |  متوسط  |  زیاد", "مدیریت ریسک معاملات", ""))

        content.addView(space(22))
        content.addView(text("سیگنال های بازار", 20, white, true))
        content.addView(space(10))

        addSignal(content, "BTC / USDT", "بیت کوین", "در انتظار تحلیل", "LONG / SHORT")
        addSignal(content, "ETH / USDT", "اتریوم", "در انتظار تحلیل", "LONG / SHORT")
        addSignal(content, "BNB / USDT", "بایننس کوین", "در انتظار تحلیل", "LONG / SHORT")
        addSignal(content, "SOL / USDT", "سولانا", "در انتظار تحلیل", "LONG / SHORT")
        addSignal(content, "XRP / USDT", "ریپل", "در انتظار تحلیل", "LONG / SHORT")

        content.addView(space(20))
        content.addView(text("معاملات آزمایشی", 20, white, true))
        content.addView(space(8))
        content.addView(card(
            "Paper Trading",
            "0 معامله باز",
            "سود و زیان مجازی: 0 USDT"
        ))

        content.addView(space(20))
        content.addView(text(
            "نسخه اولیه | Crypto Signal Pro",
            12, gray
        ))

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun addSignal(
        parent: LinearLayout,
        symbol: String,
        name: String,
        status: String,
        type: String
    ) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
            setPadding(16.dp(), 14.dp(), 16.dp(), 14.dp())
            background = rounded(panel, 14)
        }

        box.addView(text(symbol, 19, white, true))
        box.addView(text(name, 13, gray))
        box.addView(space(8))
        box.addView(text(status, 15, green, true))
        box.addView(text(type, 12, gray))

        parent.addView(box, params())
        parent.addView(space(10))
    }

    private fun card(
        title: String,
        value: String,
        subtitle: String
    ): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
            setPadding(16.dp(), 16.dp(), 16.dp(), 16.dp())
            background = rounded(panel, 16)
        }

        box.addView(text(title, 14, gray))
        box.addView(space(8))
        box.addView(text(value, 21, green, true))

        if (subtitle.isNotEmpty()) {
            box.addView(space(5))
            box.addView(text(subtitle, 12, gray))
        }

        return box
    }

    private fun text(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.CENTER_VERTICAL or Gravity.RIGHT
            typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
            setPadding(0, 4.dp(), 0, 4.dp())
        }
    }

    private fun space(height: Int): TextView {
        return TextView(this).apply {
            this.height = height.dp()
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.dp().toFloat()
        }
    }

    private fun params(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
    }

    private fun Int.dp(): Int =
        (this * resources.displayMetrics.density).toInt()
}
