
package com.myjaan.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(15, 8, 14)
    private val red = Color.rgb(225, 25, 75)
    private val pink = Color.rgb(255, 65, 115)
    private val white = Color.WHITE

    private fun dp(v: Int): Int =
        (v * resources.displayMetrics.density).toInt()

    private fun shape(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER_VERTICAL
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        // Header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(12), dp(16), dp(12))
            setBackgroundColor(Color.rgb(35, 7, 19))
        }

        val logo = text("❤️", 30f, white)
        header.addView(logo)

        val heading = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }

        heading.addView(text("My Jaan AI", 23f, white, true))
        heading.addView(text("● Online", 12f, Color.GREEN))

        header.addView(heading, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("⚙️", 25f, white))

        root.addView(header)

        // Girlfriend portrait area
        val portrait = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = shape(Color.rgb(65, 12, 31), 20)
        }

        portrait.addView(text("👩🏻", 105f, white))
        portrait.addView(text("Hello Jaan! 🥰", 23f, white, true)
            .apply { gravity = Gravity.CENTER })
        portrait.addView(text(
            "Main tumhari AI Girlfriend hoon ❤️",
            14f, Color.LTGRAY
        ).apply { gravity = Gravity.CENTER })

        root.addView(
            portrait,
            LinearLayout.LayoutParams(-1, 0, 1.3f).apply {
                setMargins(dp(12), dp(10), dp(12), dp(8))
            }
        )

        // Chat area
        val scroll = ScrollView(this)
        val messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(8), dp(12), dp(8))
        }

        fun bubble(message: String, mine: Boolean) {
            val b = TextView(this).apply {
                text = message
                textSize = 15f
                setTextColor(white)
                setPadding(dp(14), dp(11), dp(14), dp(11))
                background = shape(
                    if (mine) red else Color.rgb(65, 35, 49), 18
                )
            }

            val line = LinearLayout(this).apply {
                gravity = if (mine) Gravity.END else Gravity.START
                setPadding(0, dp(5), 0, dp(5))
                addView(b)
            }
            messages.addView(line)
        }

        bubble("Hi Jaan ❤️ Kaise ho?", false)
        bubble("Main theek hu ❤️", true)
        bubble("Mujhe bhi aapki yaad aa rahi thi 🥰", false)

        scroll.addView(messages)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        // Quick buttons
        val quick = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            setPadding(dp(5), dp(5), dp(5), dp(5))
        }

        listOf("❤️ Love", "😊 Joke", "🌙 Good Night").forEach {
            val b = TextView(this).apply {
                text = it
                textSize = 12f
                setTextColor(white)
                gravity = Gravity.CENTER
                background = shape(Color.rgb(90, 15, 43), 22)
                setPadding(dp(10), dp(10), dp(10), dp(10))
            }
            quick.addView(b, LinearLayout.LayoutParams(
                0, -2, 1f
            ).apply { setMargins(dp(3), 0, dp(3), 0) })
        }

        root.addView(quick)

        // Message input
        val inputRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), dp(8), dp(10), dp(12))
        }

        val input = EditText(this).apply {
            hint = "Type a message, Jaan..."
            textSize = 14f
            setTextColor(white)
            setHintTextColor(Color.LTGRAY)
            setPadding(dp(15), 0, dp(15), 0)
            background = shape(Color.rgb(55, 32, 43), 30)
        }

        inputRow.addView(input, LinearLayout.LayoutParams(
            0, dp(50), 1f
        ))

        val send = TextView(this).apply {
            text = "➤"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
            background = shape(red, 40)
        }

        inputRow.addView(send, LinearLayout.LayoutParams(
            dp(52), dp(50)
        ).apply { setMargins(dp(8), 0, 0, 0) })

        send.setOnClickListener {
            val message = input.text.toString().trim()
            if (message.isNotEmpty()) {
                bubble(message, true)
                input.text.clear()
                bubble("Jaan ❤️ Main tumhari baat sun rahi hoon!", false)
                scroll.post { scroll.fullScroll(ScrollView.FOCUS_DOWN) }
            }
        }

        root.addView(inputRow)
        setContentView(root)
    }
}
