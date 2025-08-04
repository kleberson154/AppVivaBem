package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R

class TemperaturaActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_temperatura)

        val temp = findViewById<android.widget.TextView>(R.id.textViewTemperatura)
        val btnVoltar = findViewById<android.widget.Button>(R.id.buttonVoltar)

        var tempValue = (35..37).random()
        var tempFloatValue = (0..9).random()

        var tempTotal = "$tempValue.$tempFloatValue"

        temp.text = tempTotal

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}