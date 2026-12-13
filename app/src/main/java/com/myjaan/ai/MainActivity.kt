package com.myjaan.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 40, 24, 20)
        layout.setBackgroundColor(Color.rgb(255, 235, 242))

        val title = TextView(this)
        title.text = "❤️ My Jaan AI ❤️"
        title.textSize = 28f
        title.gravity = Gravity.CENTER
        title.setTextColor(Color.rgb(190, 35, 100))
        layout.addView(title)

        val welcome = TextView(this)
        welcome.text = "\nHello Jaan! 🥰\nMain tumhari AI Girlfriend hoon.\n\nAaj tumhara din kaisa raha?"
        welcome.textSize = 20f
        welcome.gravity = Gravity.CENTER
        welcome.setTextColor(Color.DKGRAY)
        layout.addView(welcome)

        val chat = TextView(this)
        chat.text = "\n💕 Chalo baatein karte hain!"
        chat.textSize = 17f
        layout.addView(chat)

        val message = EditText(this)
        message.hint = "Mujhse kuch kaho jaan..."
        layout.addView(message)

        val send = Button(this)
        send.text = "Send ❤️"
        layout.addView(send)

        send.setOnClickListener {
            val msg = message.text.toString()
            if (msg.isNotBlank()) {
                chat.text = "You: $msg\n\nJaan ❤️: Main tumhari baat sun rahi hoon!"
                message.text.clear()
            }
        }

        setContentView(layout)
    }
}
