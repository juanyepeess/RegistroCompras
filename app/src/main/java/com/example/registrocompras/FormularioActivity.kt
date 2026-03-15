package com.example.registrocompras

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FormularioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val valor = findViewById<EditText>(R.id.valorCompra)
        val tipo = findViewById<Spinner>(R.id.spTipo)
        val comercio = findViewById<Spinner>(R.id.spComercio)
        val cantidad = findViewById<EditText>(R.id.cantidad)
        val registrar = findViewById<Button>(R.id.btnRegistrar)

        val tipos = arrayOf("Carnes", "Verduras", "Abarrotes", "Lácteos")
        val comercios = arrayOf("Éxito", "Alkosto", "Olímpica", "Supermercado de barrio")

        tipo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipos)
        comercio.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, comercios)

        registrar.setOnClickListener {

            val intent = Intent(this, ResumenActivity::class.java)

            intent.putExtra("valor", valor.text.toString())
            intent.putExtra("tipo", tipo.selectedItem.toString())
            intent.putExtra("comercio", comercio.selectedItem.toString())
            intent.putExtra("cantidad", cantidad.text.toString())

            startActivity(intent)
        }
    }
}