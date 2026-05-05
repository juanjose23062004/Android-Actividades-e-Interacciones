package com.example.developer

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txtMensaje: TextView
    private lateinit var nombre: EditText
    private lateinit var btnAbrir: Button

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val mensaje = result.data?.getStringExtra("mensaje")
            txtMensaje.text = mensaje
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtMensaje = findViewById(R.id.txtMensaje)
        btnAbrir = findViewById(R.id.btnAbrir)
        val boton = findViewById<Button>(R.id.button)
        nombre = findViewById(R.id.nombre)
        boton.setOnClickListener { lanzarcondiciones(null)
        }

        btnAbrir.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            launcher.launch(intent)

        }
    }
    fun lanzarcondiciones(view: View? = null){
        val i = Intent(this, SegundaActivity::class.java)
        i.putExtra("nombre", nombre.text.toString())
        startActivity(i)
//        val intent = Intent(this, SegundaActivity::class.java)
//        launcher.launch(intent)
    }
}