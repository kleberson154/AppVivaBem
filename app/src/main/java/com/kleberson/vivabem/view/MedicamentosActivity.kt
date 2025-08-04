package com.kleberson.vivabem.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kleberson.vivabem.R
import com.kleberson.vivabem.model.Medicines

class MedicamentosActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medicamentos)

        val medicineList = mutableListOf<Medicines>()
        val nameMedicamento = findViewById<android.widget.EditText>(R.id.editTextNomeMedicamento)
        val timeMedicamento = findViewById<android.widget.EditText>(R.id.editTextHorarioMedicamento)
        val btnAddMedicamento = findViewById<android.widget.Button>(R.id.buttonAddMedicamento)
        val recyclerView = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerViewMedicamentos)
        val btnVoltar = findViewById<android.widget.Button>(R.id.buttonVoltar)

        val medicineAdapter = MedicineAdapter(medicineList)
        recyclerView.adapter = medicineAdapter
        recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)

        btnAddMedicamento.setOnClickListener {
            val name = nameMedicamento.text.toString()
            val time = timeMedicamento.text.toString()

            if (name.isNotEmpty() && time.isNotEmpty()) {
                val medicine = Medicines(medicineList.size + 1, name, time)
                medicineList.add(medicine)
                medicineAdapter.notifyItemInserted(medicineList.size - 1)
                nameMedicamento.text.clear()
                timeMedicamento.text.clear()
            } else {
                android.widget.Toast.makeText(this, "Preencha todos os campos", android.widget.Toast.LENGTH_SHORT).show()
            }
        }

        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}