package com.example.developer

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SegundaActivity : AppCompatActivity() {
    private lateinit var mensaje: TextView

    private lateinit var editMensaje: EditText
    private lateinit var btnDevolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val extras = intent.extras
        val n = extras?.getString("nombre")?:"ERROR 500"

        mensaje = findViewById(R.id.mensaje)
        mensaje.setText("has ingresado tu nombre: "+n)

        editMensaje = findViewById(R.id.editMensaje)
        btnDevolver = findViewById(R.id.btnDevolver)

        btnDevolver.setOnClickListener {
            val mensaje = editMensaje.text.toString()

            val intent = Intent()
            intent.putExtra("mensaje", mensaje)

            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}