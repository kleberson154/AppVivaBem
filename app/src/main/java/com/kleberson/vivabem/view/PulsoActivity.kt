package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R

class PulsoActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pulso)

        val bpm = findViewById<TextView>(R.id.textViewBPM)
        val btnVoltar = findViewById<Button>(R.id.buttonVoltar)

        var bpmValue = (60..75).random()
        Thread {
            var direction = -1
            while (true) {
                var ramdomNum = (0..1).random()
                if (ramdomNum == 0){
                    direction *= -1
                } else {
                    bpmValue += direction
                }
                if (bpmValue < 60) {
                    bpmValue = 60
                } else if (bpmValue > 75) {
                    bpmValue = 75
                }

                runOnUiThread {
                    bpm.text = bpmValue.toString()
                }
                Thread.sleep(1000)
            }
        }.start()


        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}