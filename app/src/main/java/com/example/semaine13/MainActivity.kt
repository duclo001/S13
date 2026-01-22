package com.example.semaine13

import android.os.Bundle
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.learnhow2code.paquetdecartes.PaquetDeCartes

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val gridView = findViewById<GridView>(R.id.gridview)

        val paquetDeCartes : PaquetDeCartes = PaquetDeCartes()



    }
}