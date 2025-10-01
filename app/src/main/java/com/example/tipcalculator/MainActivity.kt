//Had to remove some stuff to make it stop giving errors, not sure if that was correct - Deja H.
// Can't figure out why app is crashing

package com.example.tipcalculator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etBillAmount = findViewById<EditText>(R.id.etBillAmount)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val btn5 = findViewById<Button>(R.id.btn5)
        val btn10 = findViewById<Button>(R.id.btn10)
        val btn15 = findViewById<Button>(R.id.btn15)
        val btn20 = findViewById<Button>(R.id.btn20)
        val btn25 = findViewById<Button>(R.id.btn25)
        val btn45 = findViewById<Button>(R.id.btn45)
        val btn50 = findViewById<Button>(R.id.btn50)

        fun calculateTip(percent: Int) {
            val billText = etBillAmount.text.toString()
            if (billText.isNotEmpty()) {
                val bill = billText.toDouble()
                val tip = bill * percent / 100
                val total = bill + tip
                tvResult.text = "Tip ($percent%): $${"%.2f".format(tip)}\nTotal: $${"%.2f".format(total)}"
            } else {
                Toast.makeText(this, "Enter bill amount", Toast.LENGTH_SHORT).show()
            }

        }
        btn5.setOnClickListener { calculateTip(5) }
        btn10.setOnClickListener { calculateTip(10) }
        btn15.setOnClickListener { calculateTip(15) }
        btn20.setOnClickListener { calculateTip(20) }
        btn25.setOnClickListener { calculateTip(25) }
        btn45.setOnClickListener { calculateTip(45) }
        btn50.setOnClickListener { calculateTip(50) }

            }
        }







