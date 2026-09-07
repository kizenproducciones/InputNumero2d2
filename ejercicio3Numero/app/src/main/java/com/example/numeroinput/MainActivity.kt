package com.example.numeroinput

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //COMP
        val btnCalc=findViewById<Button>(R.id.btnCalculo)
        val btnSalir=findViewById<Button>(R.id.btnSalir)
        val txvResultado=findViewById<TextView>(R.id.txvResultado)
        val txtNum = findViewById<EditText>(R.id.txtNumero)

        //click calcujo
        btnCalc.setOnClickListener {
            //valores
            val num=txtNum.text.toString().toIntOrNull() ?: 0
            var respuesta=0
            //calculo
            if(num<50){
                respuesta=num*3
                mensaje("$num x 3 = $respuesta")
            } else {
                respuesta=num/4
                mensaje("$num / 4 = $respuesta")
            }
            if(respuesta>=0){
                //despliega
                txvResultado.text=respuesta.toString()
            }
        }
        ///click salir completo
        btnSalir.setOnClickListener {
            finishAffinity()
        }
    }
    fun mensaje(texto: String){
        Toast.makeText(this,texto, Toast.LENGTH_LONG).show()
    }
}