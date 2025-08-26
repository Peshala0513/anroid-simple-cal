package com.example.calculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        var Answer = findViewById<TextView>(R.id.LblAns)
        Answer.setText(intent.getDoubleExtra("ANS", 0.0).toString())

        var backBtn = findViewById<Button>(R.id.BtnBack)
        backBtn.setOnClickListener {
            val int = Intent (this, MainActivity::class.java)
            startActivity(int)
            finish()
        }
    }
}