package com.example.eduread.ui.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.eduread.R
import com.example.eduread.data.repository.ChatBotRepository

class ChatBotActivity : AppCompatActivity() {

    private val repo = ChatBotRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat_bot)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sysBars.left, sysBars.top, sysBars.right, sysBars.bottom)
            insets
        }

        val tvChat = findViewById<TextView>(R.id.tvChat)
        val etMensaje = findViewById<EditText>(R.id.etMensaje)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val mensaje = etMensaje.text.toString()
            if (mensaje.isNotBlank()) {
                tvChat.append("\nTú: $mensaje")

                repo.enviarMensaje(mensaje) { respuesta ->
                    runOnUiThread {
                        tvChat.append("\nBot: ${respuesta ?: "[Error desconocido]"}\n")
                    }
                }

                etMensaje.setText("")
            }
        }
    }
}