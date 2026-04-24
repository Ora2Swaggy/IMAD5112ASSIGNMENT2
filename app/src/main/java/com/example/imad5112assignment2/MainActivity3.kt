package com.example.imad5112assignment2

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.color.utilities.Score
import org.w3c.dom.Text

class MainActivity3 : AppCompatActivity() {

    private lateinit var txtScore: TextView
    private lateinit var fdbckText2: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)


        val txtScore = findViewById<TextView>(R.id.txtScore)
        val fdbckText2 = findViewById<TextView>(R.id.fdbckText2)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)

        txtScore.text = "Score: $score\$total"


        fdbckText2.text = if (score == total) {
            "Master Hacker!"
        } else if (score >= total / 2) {
            "Stay safe online!"
        }else {
            "You need more PRACTICE!!!"

        }
    }
}