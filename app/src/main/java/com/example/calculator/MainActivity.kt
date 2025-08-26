package com.example.calculator

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculator.models.Calculator

class MainActivity : AppCompatActivity() {

    lateinit var n1FromUI: EditText
    lateinit var n2FromUI: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        n1FromUI = findViewById<EditText>(R.id.TbN1)
        n2FromUI = findViewById<EditText>(R.id.TbN2)
    }

    fun buttonClick (view: View) {
        var ans = 0.0
        val cal = Calculator (n1FromUI.text.toString().toDouble(), n2FromUI.text.toString().toDouble())

        when (view.id) {
            R.id.BtnPlus -> ans = cal.add()
            R.id.BtnMinus -> ans = cal.sub()
            R.id.BtnMul -> ans = cal.mul()
            R.id.BtnDivide -> ans = cal.div()
        }
//        Toast.makeText(this, ans.toString(), Toast.LENGTH_LONG).show()
        val intent = Intent (this, MainActivity2::class.java)
        intent.putExtra("ANS", ans)
        startActivity(intent)
        finish()
    }
}