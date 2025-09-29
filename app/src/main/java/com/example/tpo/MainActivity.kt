package com.example.tpo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var textBase:EditText
    private lateinit var textPresen:EditText
    private lateinit var textPasaje:EditText
    private lateinit var button: Button
    private lateinit var textNeto:TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textBase= findViewById(R.id.idTextSueldoBase)
        textPresen= findViewById(R.id.idTextPresentismo)
        textPasaje= findViewById(R.id.idTextPasajes)
        button= findViewById(R.id.button)
        textNeto= findViewById(R.id.textViewSueldoNeto)

        button.setOnClickListener(){
            calculadora()
        }


        }
    private fun calculadora(){
        val sueldoBasicoStr = textBase.text.toString()
        val presentismoStr = textPresen.text.toString()
        val pasajeStr = textPasaje.text.toString()

        val sueldoBasico=sueldoBasicoStr.toDoubleOrNull()?:0.0
        val presentismo=presentismoStr.toDoubleOrNull()?:0.0
        val pasaje =pasajeStr .toDoubleOrNull()?:0.0

        val jubilacion = sueldoBasico * 0.02
        val obraSociales = sueldoBasico * 0.02

        val sueldoNeto= (sueldoBasico+presentismo+pasaje)-(jubilacion+obraSociales)


        textNeto.setText("Sueldo Neto: ${sueldoNeto}")


    }

    }
