package com.example.comunicacionactivi

//import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity: AppCompatActivity() {
    private lateinit var mensaje: TextView

    public override fun onCreate(savedInstaceState: Bundle?)
    {
        super.onCreate(savedInstaceState)
        setContentView(R.layout.texto_vista)
        val extras = intent.extras
        val n = extras?.getString("nombre")?:"ERROR 500"

        mensaje = findViewById(R.id.mensaje)
        mensaje.setText("has ingresado tu nombre: "+n)
    }
}

