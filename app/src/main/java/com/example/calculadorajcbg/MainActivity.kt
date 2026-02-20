package com.example.calculadorajcbg

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var pantalla: TextView
    private var operand1: Double = 0.0
    private var pendingOperation = "="

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        pantalla = findViewById(R.id.pantalla)

        val numberButtons = listOf<Button>(
            findViewById(R.id.btn0),
            findViewById(R.id.btn1),
            findViewById(R.id.btn2),
            findViewById(R.id.btn3),
            findViewById(R.id.btn4),
            findViewById(R.id.btn5),
            findViewById(R.id.btn6),
            findViewById(R.id.btn7),
            findViewById(R.id.btn8),
            findViewById(R.id.btn9)
        )

        for (button in numberButtons) {
            button.setOnClickListener { onNumberClick(button) }
        }

        val operatorButtons = listOf<Button>(
            findViewById(R.id.btnSuma),
            findViewById(R.id.btnResta),
            findViewById(R.id.btnMultiplicacion),
            findViewById(R.id.btnDivision)
        )

        for (button in operatorButtons) {
            button.setOnClickListener { onOperatorClick(button) }
        }

        findViewById<Button>(R.id.btnIgual).setOnClickListener { onEqualsClick() }
        findViewById<Button>(R.id.btnBorrar).setOnClickListener { onClearClick() }
    }

    private fun onNumberClick(button: Button) {
        pantalla.append(button.text)
    }

    private fun onOperatorClick(button: Button) {
        val operand2 = pantalla.text.toString().toDoubleOrNull()
        if (operand2 != null) {
            performOperation(operand2)
        }
        pendingOperation = button.text.toString()
        pantalla.text = ""
    }

    private fun onEqualsClick() {
        val operand2 = pantalla.text.toString().toDoubleOrNull()
        if (operand2 != null) {
            performOperation(operand2)
        }
        pendingOperation = "="
    }

    private fun onClearClick() {
        pantalla.text = ""
        operand1 = 0.0
        pendingOperation = "="
    }

    private fun performOperation(operand2: Double) {
        when (pendingOperation) {
            "=" -> operand1 = operand2
            "+" -> operand1 += operand2
            "-" -> operand1 -= operand2
            "*" -> operand1 *= operand2
            "/" -> {
                if (operand2 != 0.0) {
                    operand1 /= operand2
                } else {
                    pantalla.text = "Error"
                    return
                }
            }
        }
        pantalla.text = operand1.toString()
    }
}