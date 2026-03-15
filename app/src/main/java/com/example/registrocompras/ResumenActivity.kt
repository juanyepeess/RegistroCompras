package com.example.registrocompras

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResumenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumen)

        val datos = findViewById<TextView>(R.id.txtDatos)
        val salir = findViewById<Button>(R.id.btnSalir)

        val valor = intent.getStringExtra("valor")
        val tipo = intent.getStringExtra("tipo")
        val comercio = intent.getStringExtra("comercio")
        val cantidad = intent.getStringExtra("cantidad")

        datos.text = """
            Valor: $valor
            
            Tipo de compra: $tipo
            
            Comercio: $comercio
            
            Cantidad: $cantidad
        """.trimIndent()

        salir.setOnClickListener {
            finishAffinity()   // Cierra toda la aplicación
        }
    }
}