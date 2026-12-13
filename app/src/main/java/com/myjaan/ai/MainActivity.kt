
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
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 10, 15)
    private val card = Color.rgb(31, 23, 31)
    private val bubble = Color.rgb(53, 38, 49)
    private val red = Color.rgb(174, 22, 69)
    private val pink = Color.rgb(238, 35, 91)
    private val gold = Color.rgb(226, 190, 145)
    private val white = Color.WHITE

    private lateinit var messages: LinearLayout
    private lateinit var scroll: ScrollView
    private lateinit var send: TextView
    private lateinit var input: EditText

    private fun dp(v: Int): Int =
        (v * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int): GradientDrawable {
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

    private fun addBubble(message: String, mine: Boolean) {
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

    private fun askGemini(message: String) {
        Thread {
            var reply: String

            try {
                val connection = URL(
                    "https://my-jaan-ai.najsbsahsush.workers.dev/"
                ).openConnection() as HttpURLConnection

                connection.requestMethod = "POST"
                connection.connectTimeout = 20000
                connection.readTimeout = 30000
                connection.doOutput = true

                connection.setRequestProperty(
                    "Content-Type",
                    "application/json"
                )

                val requestBody = JSONObject()
                    .put("message", message)
                    .toString()

                connection.outputStream.use {
                    it.write(requestBody.toByteArray(Charsets.UTF_8))
                }

                val status = connection.responseCode

                val responseStream =
                    if (status in 200..299) {
                        connection.inputStream
                    } else {
                        connection.errorStream
                    }

                val responseText = responseStream
                    ?.bufferedReader()
                    ?.use { it.readText() } ?: ""

                connection.disconnect()

                if (status in 200..299) {
                    reply = JSONObject(responseText)
                        .optString(
                            "reply",
                            "Jaan, mujhe dobara batao ❤️"
                        )
                } else {
                    val errorJson = try {
                        JSONObject(responseText)
                    } catch (e: Exception) {
                        JSONObject()
                    }

                    val details = errorJson.optString(
                        "details",
                        errorJson.optString(
                            "error",
                            responseText.ifBlank { "Unknown error" }
                        )
                    )

                    reply = "Server Error $status: $details"
                }

            } catch (e: Exception) {
                reply = "Connection Error: ${e.message}"
            }

            runOnUiThread {
                addBubble(reply, false)
                send.isEnabled = true
                send.alpha = 1f
            }
        }.start()
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()

        if (message.isNotEmpty()) {
            addBubble(message, true)
            input.text.clear()

            addBubble("Jaan, tumhare liye soch rahi hoon... ❤️", false)

            send.isEnabled = false
            send.alpha = 0.5f

            askGemini(message)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(25, 12, 21)
        window.navigationBarColor = bg

        if (android.os.Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(true)
        }

        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        )

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            fitsSystemWindows = true
        }

        // HEADER
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(10), dp(16), dp(10))
            setBackgroundColor(Color.rgb(25, 12, 21))
        }

        header.addView(makeText("❤️", 27f, white))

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

        // PROFILE CARD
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
            LinearLayout.LayoutParams(dp(95), dp(100))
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

        profileText.addView(
            makeText("Always here for you ❤️", 12f, Color.LTGRAY)
        )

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

        // CHAT AREA
        scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
        }

        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(13), dp(12), dp(13), dp(12))
        }

        scroll.addView(messages)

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

        input = EditText(this).apply {
            hint = "Message your Jaan..."
            textSize = 14f
            setTextColor(white)
            setHintTextColor(Color.LTGRAY)
            setSingleLine(true)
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

        send = TextView(this).apply {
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
