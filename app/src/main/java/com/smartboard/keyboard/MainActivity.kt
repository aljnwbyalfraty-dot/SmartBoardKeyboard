package com.smartboard.keyboard

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "SmartBoard - AR / EN / FR"
            textSize = 20f
        }

        val input = EditText(this).apply {
            hint = "اكتب هنا أو جرب الكيبورد..."
        }

        val btnDone = Button(this).apply {
            text = "تم"
        }

        btnDone.setOnClickListener {
            input.clearFocus()
        }

        layout.addView(title)
        layout.addView(input)
        layout.addView(btnDone)

        setContentView(layout)
    }
}
