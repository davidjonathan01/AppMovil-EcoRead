package com.example.eduread

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.eduread.ui.view.CuentosActivity
import com.example.eduread.ui.view.LoginActivity
import com.example.eduread.ui.view.RegisterActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = Intent(this, CuentosActivity::class.java).apply {
            putExtra("usuario_id", 1)   // ID de usuario "fake" o de pruebas
        }
        startActivity(intent)
        finish()  // Cerramos MainActivity para que no se pueda volver atrás al login

//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//        val btnInicio: Button = findViewById(R.id.buttonIniciarSesion)
//        btnInicio.setOnClickListener(){
//            val intent: Intent = Intent(this, LoginActivity:: class.java)
//            startActivity(intent)
//        }

    }
}