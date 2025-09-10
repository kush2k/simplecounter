package com.example.simplecounter

import android.os.Bundle
import android.util.TypedValue
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    var counter = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val button = findViewById<Button>(R.id.button)
        val params = button.layoutParams
        params.width = (200 * resources.displayMetrics.density).toInt() // Convert dp to pixels
        params.height = (80 * resources.displayMetrics.density).toInt()
        button.layoutParams = params
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 36f)
        val textView = findViewById<TextView>(R.id.textView)
        textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 48f)
        button.setOnClickListener {
           // Toast.makeText(it.context, "Clicked Button!", Toast.LENGTH_SHORT).show()
            counter++
            textView.text = counter.toString()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}