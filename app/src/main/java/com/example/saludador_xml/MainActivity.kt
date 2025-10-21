package com.example.saludador_xml

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    // Variables globales para acceder desde cualquier función
    private lateinit var etNombre: EditText
    private lateinit var tvMensaje: TextView
    private lateinit var tvContador: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Conectar los elementos del XML con variables
        etNombre = findViewById(R.id.etNombre)
        val btnSaludar = findViewById<Button>(R.id.btnSaludar)
        tvMensaje = findViewById(R.id.tvMensaje)
        tvContador = findViewById(R.id.tvContador)

        // 2. Configurar qué pasa cuando se pulsa el botón
        btnSaludar.setOnClickListener {
            // Obtener el texto escrito en el campo
            val nombre = etNombre.text.toString()

            // 3. Decidir qué mensaje mostrar
            if (nombre.isEmpty()) {
                // Si está vacío
                tvMensaje.text = "Introduce tu nombre"
            } else {
                // Si tiene texto
                tvMensaje.text = "👋 Hola, $nombre"
            }

            // RETO 2: Ocultar el teclado
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(etNombre.windowToken, 0)
        }

        // RETO 1: Habilitar/deshabilitar botón según haya texto
        etNombre.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // No necesitamos hacer nada aquí
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Habilitar el botón solo si hay texto
                btnSaludar.isEnabled = s?.isNotEmpty() == true

                // RETO 3: Actualizar contador de caracteres
                val longitud = s?.length ?: 0
                tvContador.text = "$longitud / 20"
            }

            override fun afterTextChanged(s: Editable?) {
                // No necesitamos hacer nada aquí
            }
        })
    }

    // RETO 4: Resetear UI al salir de la app
    override fun onStop() {
        super.onStop()
        resetUi()
    }

    // Función para limpiar la interfaz
    private fun resetUi() {
        etNombre.text.clear()
        tvMensaje.text = ""
        tvContador.text = "0 / 20"
    }
}