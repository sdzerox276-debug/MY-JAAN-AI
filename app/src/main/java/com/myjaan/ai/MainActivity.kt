
package com.myjaan.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 10, 15)
    private val card = Color.rgb(31, 23, 31)
    private val bubble = Color.rgb(53, 38, 49)
    private val red = Color.rgb(174, 22, 69)
    private val pink = Color.rgb(238, 54, 105)
    private val gold = Color.rgb(226, 190, 145)
    private val white = Color.WHITE

    private fun dp(v: Int): Int =
        (v * resources.displayMetrics.density).toInt()

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun makeText(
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

        window.statusBarColor = Color.rgb(25, 12, 21)
        window.navigationBarColor = bg
        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        // TOP HEADER
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(10), dp(16), dp(10))
            setBackgroundColor(Color.rgb(25, 12, 21))
        }

        val logo = makeText("❤️", 27f, white)
        header.addView(logo)

        val titleBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), 0, 0, 0)
        }

        titleBox.addView(
            makeText("My Jaan AI", 20f, white, true)
        )

        titleBox.addView(
            makeText("● Online", 12f, Color.rgb(90, 220, 135))
        )

        header.addView(
            titleBox,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        val settings = makeText("⚙", 25f, gold)
        settings.gravity = Gravity.CENTER
        settings.setOnClickListener {
            Toast.makeText(
                this,
                "Settings coming soon ❤️",
                Toast.LENGTH_SHORT
            ).show()
        }

        header.addView(settings)
        root.addView(header)

        // GIRLFRIEND PROFILE CARD
        val profile = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(12), dp(14), dp(12))
            background = rounded(card, 22)
        }

        val avatar = TextView(this).apply {
            text = "👩🏻"
            textSize = 55f
            gravity = Gravity.CENTER
            background = rounded(Color.rgb(76, 35, 54), 60)
        }

        profile.addView(
            avatar,
            LinearLayout.LayoutParams(dp(100), dp(110))
        )

        val profileText = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(13), 0, 0, 0)
        }

        profileText.addView(
            makeText("Hello Jaan! 🥰", 21f, white, true)
        )

        profileText.addView(
            makeText("Your AI Companion", 13f, gold)
        )

        val smallGap = TextView(this).apply {
            text = "Always here for you ❤️"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, dp(7), 0, 0)
        }

        profileText.addView(smallGap)

        profile.addView(
            profileText,
            LinearLayout.LayoutParams(0, -2, 1f)
        )

        root.addView(
            profile,
            LinearLayout.LayoutParams(-1, -2).apply {
                setMargins(dp(12), dp(12), dp(12), dp(5))
            }
        )

        // CHAT MESSAGES
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
        }

        val messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(13), dp(12), dp(13), dp(12))
        }

        scroll.addView(messages)

        fun addBubble(message: String, mine: Boolean) {

            val messageText = TextView(this).apply {
                text = message
                textSize = 15f
                setTextColor(white)
                setPadding(dp(15), dp(11), dp(15), dp(11))
                maxWidth = dp(290)

                background = rounded(
                    if (mine) red else bubble,
                    19
                )
            }

            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = if (mine) Gravity.END else Gravity.START
                setPadding(0, dp(5), 0, dp(5))
                addView(messageText)
            }

            messages.addView(line)

            scroll.post {
                scroll.fullScroll(ScrollView.FOCUS_DOWN)
            }
        }

        val today = makeText("TODAY", 11f, gold, true)
        today.gravity = Gravity.CENTER
        today.setPadding(0, dp(5), 0, dp(12))
        messages.addView(today)

        addBubble("Hi Jaan ❤️ Kaise ho?", false)
        addBubble("Main tumhari AI companion hoon 🥰", false)
        addBubble("Aaj tumhara din kaisa raha?", false)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        // MESSAGE INPUT
        val inputRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), dp(8), dp(10), dp(8))
        }

        val input = EditText(this).apply {
            hint = "Message your Jaan..."
            textSize = 14f
            setTextColor(white)
            setHintTextColor(Color.LTGRAY)
            singleLine = true
            imeOptions = EditorInfo.IME_ACTION_SEND
            setPadding(dp(15), 0, dp(10), 0)
            background = rounded(card, 30)
        }

        inputRow.addView(
            input,
            LinearLayout.LayoutParams(0, dp(52), 1f)
        )

        val mic = TextView(this).apply {
            text = "🎙"
            textSize = 21f
            gravity = Gravity.CENTER
            setTextColor(gold)
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Voice feature coming soon 🎙",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        inputRow.addView(
            mic,
            LinearLayout.LayoutParams(dp(42), dp(50))
        )

        val send = TextView(this).apply {
            text = "➤"
            textSize = 23f
            gravity = Gravity.CENTER
            setTextColor(white)
            background = rounded(pink, 40)
        }

        inputRow.addView(
            send,
            LinearLayout.LayoutParams(dp(50), dp(50)).apply {
                setMargins(dp(5), 0, 0, 0)
            }
        )

        fun sendMessage() {
            val message = input.text.toString().trim()

            if (message.isNotEmpty()) {
                addBubble(message, true)
                input.text.clear()

                // Temporary demo reply.
                addBubble(
                    "Aww Jaan ❤️ Main tumhari baat sun rahi hoon! 🥰",
                    false
                )
            }
        }

        send.setOnClickListener {
            sendMessage()
        }

        input.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage()
                true
            } else {
                false
            }
        }

        root.addView(inputRow)

        // BOTTOM NAVIGATION
        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(5), dp(8), dp(5), dp(10))
            setBackgroundColor(Color.rgb(25, 15, 23))
        }

        fun navItem(icon: String, label: String, active: Boolean) {
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(5), dp(3), dp(5), dp(3))
            }

            val iconText = makeText(
                icon,
                21f,
                if (active) pink else Color.LTGRAY
            )
            iconText.gravity = Gravity.CENTER

            val labelText = makeText(
                label,
                10f,
                if (active) pink else Color.LTGRAY
            )
            labelText.gravity = Gravity.CENTER

            item.addView(iconText)
            item.addView(labelText)

            item.setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "$label coming soon ❤️",
                    Toast.LENGTH_SHORT
                ).show()
            }

            navigation.addView(
                item,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
        }

        navItem("⌂", "Home", true)
        navItem("◷", "History", false)
        navItem("✧", "Explore", false)
        navItem("♙", "Profile", false)

        root.addView(navigation)

        setContentView(root)
    }
}
