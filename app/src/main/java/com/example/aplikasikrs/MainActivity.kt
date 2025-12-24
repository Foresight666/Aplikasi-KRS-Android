package com.example.aplikasikrs

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNim = findViewById<EditText>(R.id.etNim)
        val etNama = findViewById<EditText>(R.id.etNama)
        val cbPBO = findViewById<CheckBox>(R.id.cbPBO)
        val cbMobile = findViewById<CheckBox>(R.id.cbMobile)
        val cbWeb = findViewById<CheckBox>(R.id.cbWeb)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnSubmit.setOnClickListener {

            val nim = etNim.text.toString()
            val nama = etNama.text.toString()

            val matkul = mutableListOf<String>()

            if (cbPBO.isChecked) matkul.add("PBO")
            if (cbMobile.isChecked) matkul.add("Mobile")
            if (cbWeb.isChecked) matkul.add("Web")

            if (nim.isEmpty() || nama.isEmpty() || matkul.isEmpty()) {
                Toast.makeText(this, "Lengkapi data KRS!", Toast.LENGTH_SHORT).show()
            } else {
                val hasil = """
                    NIM: $nim
                    Nama: $nama
                    Mata Kuliah:
                    - ${matkul.joinToString("\n- ")}
                """.trimIndent()

                tvHasil.text = hasil
            }
        }
    }
}
