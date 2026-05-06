package com.example.eje3

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnEnviarPersona: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        btnEnviarPersona = findViewById(R.id.btnEnviarPersona)

        btnEnviarPersona.setOnClickListener {

            val persona = Persona("Maikol Gonzalias", 20)

            val intent = Intent(this, SegundaActivity::class.java)

            intent.putExtra("PERSONA", persona)

            startActivity(intent)
        }
    }
}