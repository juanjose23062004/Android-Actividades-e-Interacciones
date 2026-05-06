package com.example.eje3

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.example.eje3.Persona

class SegundaActivity : AppCompatActivity() {

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val textViewNombre = findViewById<TextView>(R.id.textViewNombre)
        val textViewEdad = findViewById<TextView>(R.id.textViewEdad)

        val persona = intent.getSerializableExtra("PERSONA", Persona::class.java)

        textViewNombre.text = "Nombre: ${persona?.nombre ?: "No recibido"}"
        textViewEdad.text = "Edad: ${persona?.edad ?: 0} años"
    }
}