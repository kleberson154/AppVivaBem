package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R

class LoginActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.editTextEmailLogin)
        val cod = findViewById<EditText>(R.id.editTextCODLogin)
        val btnLogin = findViewById<Button>(R.id.buttonLogin)

        btnLogin.setOnClickListener {
            val emailText = email.text.toString()
            val codText = cod.text.toString()

            if (emailText.isNotEmpty() && codText.isNotEmpty()) {
                startActivity(Intent(this, MainActivity::class.java))
            } else {
                if (emailText.isEmpty()) {
                    email.error = "Email é obrigatório"
                }
                if (codText.isEmpty()) {
                    cod.error = "Código é obrigatório"
                }
            }
        }
    }
}