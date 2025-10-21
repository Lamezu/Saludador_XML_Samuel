📱 XML — Saludador

Tu primer formulario en Android clásico: EditText + Button + TextView.
Este proyecto permite capturar texto, reaccionar a un evento de click y actualizar la interfaz dinámicamente.

🧭 Objetivo del ejercicio

Practicar el desarrollo de interfaces en Android Studio utilizando XML y Kotlin (Activity):

Crear un formulario sencillo.

Capturar un nombre desde un EditText.

Mostrar un saludo al presionar un botón.

Aplicar buenas prácticas básicas de UI.

🧰 Tecnologías utilizadas

Lenguaje: Kotlin

Diseño: XML clásico (View System)

IDE: Android Studio

SDK mínimo: 21

Target SDK: 34

📝 Enunciado original

Crear un nuevo proyecto HelloFormXML (Empty Activity en Kotlin).

Diseñar un layout con:

LinearLayout vertical.

EditText (etNombre) para escribir el nombre.

Button (btnSaludar) con texto “Saludar”.

TextView (tvMensaje) para mostrar el saludo.

En MainActivity.kt:

Asociar elementos con findViewById.

Configurar setOnClickListener en el botón.

Mostrar:

“Introduce tu nombre” si el campo está vacío.

“👋 Hola, <nombre>” si hay texto.

🧪 Funcionalidades implementadas
Funcionalidad	Descripción	Estado ✅
Captura de nombre	Se obtiene el texto escrito en el EditText.	✅
Saludo dinámico	Al pulsar el botón, muestra el saludo personalizado o mensaje de advertencia.	✅
Habilitar/deshabilitar botón	El botón se activa solo cuando hay texto en el campo.	✅ (Reto 1)
Ocultar teclado	Se cierra automáticamente tras pulsar “Saludar”.	✅ (Reto 2)
Contador de caracteres	Se actualiza en tiempo real, mostrando “x / 20”.	✅ (Reto 3)
Reseteo de UI	Al salir de la app (onStop()), se limpia todo el formulario.	✅ (Reto 4)
🖼️ Estructura de la interfaz
activity_main.xml
│
├── LinearLayout (vertical)
│   ├── TextView     → Título
│   ├── EditText     → Campo para escribir el nombre
│   ├── TextView     → Contador de caracteres
│   ├── Button       → Botón “Saludar”
│   └── TextView     → Mensaje de saludo

🧠 Código clave
Evento de click en el botón
btnSaludar.setOnClickListener {
    val nombre = etNombre.text.toString()
    if (nombre.isEmpty()) {
        tvMensaje.text = "Introduce tu nombre"
    } else {
        tvMensaje.text = "👋 Hola, $nombre"
    }

    // Ocultar teclado
    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.hideSoftInputFromWindow(etNombre.windowToken, 0)
}

TextWatcher para contador y habilitar botón
etNombre.addTextChangedListener(object : TextWatcher {
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        btnSaludar.isEnabled = s?.isNotEmpty() == true
        val longitud = s?.length ?: 0
        tvContador.text = "$longitud / 20"
    }
    override fun beforeTextChanged(...) {}
    override fun afterTextChanged(...) {}
})

Limpieza de interfaz al salir
override fun onStop() {
    super.onStop()
    resetUi()
}

private fun resetUi() {
    etNombre.text.clear()
    tvMensaje.text = ""
    tvContador.text = "0 / 20"
}

🧭 Ciclo de vida aplicado

onCreate() → Inicializa UI, listeners y lógica base.

onStop() → Restablece la interfaz para que esté limpia al volver a abrir la app.

📈 Retos cumplidos

✅ Reto 1: Deshabilitar botón si no hay texto.

✅ Reto 2: Ocultar teclado al presionar el botón.

✅ Reto 3: Añadir contador de caracteres.

✅ Reto 4: Resetear la UI al salir.

💡 Estos retos suman hasta +3 puntos extra en la evaluación del ejercicio.

🚀 Cómo ejecutar

Clonar el repositorio o abrir el proyecto en Android Studio.

Compilar y ejecutar en un emulador o dispositivo físico.

Escribir un nombre y pulsar “Saludar”.

Observar cómo la UI reacciona dinámicamente.
