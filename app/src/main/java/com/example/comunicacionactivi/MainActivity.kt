package com.example.comunicacionactivi

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    private lateinit var nombre: EditText
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val boton = findViewById<Button>(R.id.button)
        nombre = findViewById(R.id.nombre)
        boton.setOnClickListener { lanzarcondiciones(null)
        }

    }
    fun lanzarcondiciones(view: View? = null){
        val i = Intent(this, SegundaActivity::class.java)
        i.putExtra("nombre", nombre.text.toString())
        startActivity(i)
    }
}