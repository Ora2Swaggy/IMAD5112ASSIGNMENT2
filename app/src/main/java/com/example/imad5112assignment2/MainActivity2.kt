package com.example.imad5112assignment2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
class MainActivity2 : AppCompatActivity() {


 private var currentIndex: Int = 0
    private var score = 0

    private val questions = arrayOf(
        "Using a VPN always keeps you completely anonymous on the internet.",
        "Strong passwords should consist of a series of letters, symbols and numbers.",
        "Private Wi-Fi is totally unsafe to use",
        "Clicking unknown email links can be dangerous."
    )
      private val answers = arrayOf(
          false,
          true,
          false,
          true,
      )
    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = answers[currentIndex]

        if (userAnswer == correctAnswer) {
            val fdbckText = "Correct! That's a time-saver!"
        } else {
            val fdbckText = "Wrong! That's just an urban myth."
        }
    }
    private fun loadQuestion(){
        val qstnText = questions[currentIndex]
        val fdbckText = ""
    }
    private fun goToNextQuestion(){
        currentIndex++
        if (currentIndex< questions.size) {
            loadQuestion()
        }else{
            val intent = Intent (this, MainActivity3::class.java)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", questions.size)
            startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val qstnText = findViewById<TextView>(R.id.qstnText)
        val fdbckText = findViewById<TextView>(R.id.fdbckText)
        val btnTrue = findViewById<Button>(R.id.btnTrue)
        val btnFalse = findViewById<Button>(R.id.btnFalse)
        val btnNext = findViewById<Button>(R.id.btnNext)

       btnTrue.setOnClickListener {
           checkAnswer(true)

       }
     btnFalse.setOnClickListener {
         checkAnswer(false)
       }
        btnNext.setOnClickListener {  }












        }
    }
