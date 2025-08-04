package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val linkTextPressao = findViewById<TextView>(R.id.textViewPressao)
        val linkImagePressao = findViewById<ImageView>(R.id.imageViewPressao)

        val linkTextPulso = findViewById<TextView>(R.id.textViewPulso)
        val linkImagePulso = findViewById<ImageView>(R.id.imageViewPulso)

        val linkTextTemperatura = findViewById<TextView>(R.id.textViewLinkTemperatura)
        val linkImageTemperatura = findViewById<ImageView>(R.id.imageViewLinkTemperatura)

        val linkTextMedicamantos = findViewById<TextView>(R.id.textViewLinkMedicamento)
        val linkImageMedicamentos = findViewById<ImageView>(R.id.imageViewLinkMedicamento)

        val linkTextLembrete = findViewById<TextView>(R.id.textViewLinkLembrete)
        val linkImageLembrete = findViewById<ImageView>(R.id.imageViewLinkLembrete)

        val linkTextSos = findViewById<TextView>(R.id.textViewLinkSocorro)
        val linkImageSos = findViewById<ImageView>(R.id.imageViewLinkSocorro)

        val linkTextLocalizacao = findViewById<TextView>(R.id.textViewLinkLocalizacao)
        val linkImageLocalizacao = findViewById<ImageView>(R.id.imageViewLinkLocalizacao)

        val btnPremium = findViewById<TextView>(R.id.buttonLinkPremium)

        linkTextPressao.setOnClickListener {
            startActivity(Intent(this, PressaoActivity::class.java))
        }
        linkImagePressao.setOnClickListener {
            startActivity(Intent(this, PressaoActivity::class.java))
        }

        linkTextPulso.setOnClickListener {
            startActivity(Intent(this, PulsoActivity::class.java))
        }
        linkImagePulso.setOnClickListener {
            startActivity(Intent(this, PulsoActivity::class.java))
        }

        linkTextTemperatura.setOnClickListener {
            startActivity(Intent(this, TemperaturaActivity::class.java))
        }
        linkImageTemperatura.setOnClickListener {
            startActivity(Intent(this, TemperaturaActivity::class.java))
        }

        linkTextMedicamantos.setOnClickListener {
            startActivity(Intent(this, MedicamentosActivity::class.java))
        }
        linkImageMedicamentos.setOnClickListener {
            startActivity(Intent(this, MedicamentosActivity::class.java))
        }

        linkTextLembrete.setOnClickListener {
            startActivity(Intent(this, LembreteActivity::class.java))
        }
        linkImageLembrete.setOnClickListener {
            startActivity(Intent(this, LembreteActivity::class.java))
        }

        linkTextSos.setOnClickListener {
            startActivity(Intent(this, SosActivity::class.java))
        }
        linkImageSos.setOnClickListener {
            startActivity(Intent(this, SosActivity::class.java))
        }

        linkTextLocalizacao.setOnClickListener {
            startActivity(Intent(this, LocalizacaoActivity::class.java))
        }
        linkImageLocalizacao.setOnClickListener {
            startActivity(Intent(this, LocalizacaoActivity::class.java))
        }

        btnPremium.setOnClickListener {
            startActivity(Intent(this, PremiumActivity::class.java))
        }
    }
}
