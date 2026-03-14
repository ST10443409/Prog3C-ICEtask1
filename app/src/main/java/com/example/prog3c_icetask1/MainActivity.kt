package com.example.prog3c_icetask1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

// This is our main screen of the app!
// AppCompatActivity just means it's a regular Android screen
class MainActivity : AppCompatActivity() {

    // I'm going to store what's on the display here
    var currentNumber = ""
    var firstNumber = 0.0
    var secondNumber = 0.0

    // This keeps track of which button was pressed (+, -, x, /)
    var operatorPressed = ""

    // I use this to know if we should clear the screen for a new number
    var shouldClearDisplay = false

    // This runs when the app first opens
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This links to our activity_main.xml layout file
        setContentView(R.layout.activity_main)

        // Finding the display text view on screen
        val display = findViewById<TextView>(R.id.tvDisplay)

        // --- NUMBER BUTTONS ---
        // I'm doing each one manually so I can understand what's happening

        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btnDot = findViewById<Button>(R.id.btnDot)

        // --- OPERATOR BUTTONS ---
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)

        // --- SPECIAL BUTTONS ---
        val btnEquals = findViewById<Button>(R.id.btnEquals)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnPlusMinus = findViewById<Button>(R.id.btnPlusMinus)
        val btnPercent = findViewById<Button>(R.id.btnPercent)

        // ---- WHAT HAPPENS WHEN NUMBER BUTTONS ARE CLICKED ----
        // I made a little helper function below to avoid repeating myself too much

        btn0.setOnClickListener { numberClicked("0", display) }
        btn1.setOnClickListener { numberClicked("1", display) }
        btn2.setOnClickListener { numberClicked("2", display) }
        btn3.setOnClickListener { numberClicked("3", display) }
        btn4.setOnClickListener { numberClicked("4", display) }
        btn5.setOnClickListener { numberClicked("5", display) }
        btn6.setOnClickListener { numberClicked("6", display) }
        btn7.setOnClickListener { numberClicked("7", display) }
        btn8.setOnClickListener { numberClicked("8", display) }
        btn9.setOnClickListener { numberClicked("9", display) }

        // Decimal point - only add it if there isn't one already
        btnDot.setOnClickListener {
            if (!currentNumber.contains(".")) {
                if (currentNumber.isEmpty()) {
                    currentNumber = "0"
                }
                numberClicked(".", display)
            }
        }

        // ---- WHAT HAPPENS WHEN OPERATOR BUTTONS ARE CLICKED ----

        btnAdd.setOnClickListener {
            operatorClicked("+")
            firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
            shouldClearDisplay = true
        }

        btnSubtract.setOnClickListener {
            operatorClicked("-")
            firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
            shouldClearDisplay = true
        }

        btnMultiply.setOnClickListener {
            operatorClicked("×")
            firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
            shouldClearDisplay = true
        }

        btnDivide.setOnClickListener {
            operatorClicked("÷")
            firstNumber = currentNumber.toDoubleOrNull() ?: 0.0
            shouldClearDisplay = true
        }

        // ---- EQUALS BUTTON ----
        btnEquals.setOnClickListener {
            // Only do the math if we actually pressed an operator before
            if (operatorPressed.isNotEmpty()) {
                secondNumber = currentNumber.toDoubleOrNull() ?: 0.0

                // Do the actual math based on which operator was picked
                val result = when (operatorPressed) {
                    "+" -> firstNumber + secondNumber
                    "-" -> firstNumber - secondNumber
                    "×" -> firstNumber * secondNumber
                    "÷" -> {
                        // Can't divide by zero!
                        if (secondNumber == 0.0) {
                            display.text = "Error"
                            currentNumber = ""
                            operatorPressed = ""
                            return@setOnClickListener
                        }
                        firstNumber / secondNumber
                    }
                    else -> 0.0
                }

                // Show the result nicely
                // If result has no decimal part, show as whole number
                currentNumber = if (result == result.toLong().toDouble()) {
                    result.toLong().toString()
                } else {
                    result.toString()
                }

                display.text = currentNumber
                operatorPressed = ""
                shouldClearDisplay = true
            }
        }

        // ---- CLEAR BUTTON ----
        btnClear.setOnClickListener {
            currentNumber = ""
            firstNumber = 0.0
            secondNumber = 0.0
            operatorPressed = ""
            shouldClearDisplay = false
            display.text = "0"
        }

        // ---- PLUS/MINUS BUTTON (flip the sign) ----
        btnPlusMinus.setOnClickListener {
            if (currentNumber.isNotEmpty() && currentNumber != "0") {
                currentNumber = if (currentNumber.startsWith("-")) {
                    // Remove the minus sign
                    currentNumber.substring(1)
                } else {
                    // Add a minus sign
                    "-$currentNumber"
                }
                display.text = currentNumber
            }
        }

        // ---- PERCENT BUTTON ----
        btnPercent.setOnClickListener {
            val number = currentNumber.toDoubleOrNull() ?: 0.0
            val result = number / 100

            currentNumber = if (result == result.toLong().toDouble()) {
                result.toLong().toString()
            } else {
                result.toString()
            }

            display.text = currentNumber
        }
    }

    // Helper function - called when any number is tapped
    // This keeps the onClick code above cleaner
    fun numberClicked(num: String, display: TextView) {
        // If we just pressed an operator, start fresh
        if (shouldClearDisplay) {
            currentNumber = ""
            shouldClearDisplay = false
        }

        // Don't let the number get too long on screen
        if (currentNumber.length < 10) {
            currentNumber += num
            display.text = currentNumber
        }
    }

    // Helper function for when an operator button is tapped
    fun operatorClicked(op: String) {
        operatorPressed = op
    }
}