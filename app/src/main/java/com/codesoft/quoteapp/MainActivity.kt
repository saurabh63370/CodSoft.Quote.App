package com.codesoft.quoteapp

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuoteText: TextView
    private lateinit var btnNewQuote: Button
    private lateinit var btnShareQuote: Button
    private lateinit var btnFavoriteQuote: Button
    private lateinit var sharedPreferences: SharedPreferences

    private val quotesList = arrayOf(
        "The only way to do great work is to love what you do.",
        "Success is not final, failure is not fatal: it is the courage to continue that counts.",
        "Believe you can and you're halfway there.",
        "Your time is limited, so don't waste it living someone else's life.",
        "The best way to predict the future is to create it.",
        "Action is the foundational key to all success.",
        "Opportunities don't happen. You create them."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        tvQuoteText = findViewById(R.id.tvQuoteText)
        btnNewQuote = findViewById(R.id.btnNewQuote)
        btnShareQuote = findViewById(R.id.btnShareQuote)
        btnFavoriteQuote = findViewById(R.id.btnFavoriteQuote)


        sharedPreferences = getSharedPreferences("QuotePrefs", Context.MODE_PRIVATE)


        displayRandomQuote()


        btnNewQuote.setOnClickListener {
            displayRandomQuote()
        }

        btnShareQuote.setOnClickListener {
            val currentQuote = tvQuoteText.text.toString()
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, currentQuote)
            }
            startActivity(Intent.createChooser(shareIntent, "Share quote via"))
        }


        btnFavoriteQuote.setOnClickListener {
            val currentQuote = tvQuoteText.text.toString()
            val editor = sharedPreferences.edit()
            editor.putString("favorite_quote", currentQuote)
            editor.apply()
            Toast.makeText(this, "Saved to favorites!", Toast.LENGTH_SHORT).show()
        }
    }


    private fun displayRandomQuote() {
        val randomIndex = Random.nextInt(quotesList.size)
        tvQuoteText.text = quotesList[randomIndex]
    }
}