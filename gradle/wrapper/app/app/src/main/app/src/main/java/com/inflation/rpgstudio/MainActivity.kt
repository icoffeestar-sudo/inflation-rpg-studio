package com.inflation.rpgstudio

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = TextView(this).apply {
            text = "Inflation RPG Studio Ready"
            textSize = 20f
            setPadding(48, 96, 48, 48)
        }
        setContentView(view)
    }
}
