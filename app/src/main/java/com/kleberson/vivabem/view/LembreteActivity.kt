package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R

class LembreteActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lembrete)

        val btnVoltar = findViewById<android.widget.Button>(R.id.buttonVoltar)
        val linkPremium = findViewById<android.widget.TextView>(R.id.textViewLinkPremium)

        linkPremium.setOnClickListener {
            startActivity(Intent(this, PremiumActivity::class.java))
        }

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}