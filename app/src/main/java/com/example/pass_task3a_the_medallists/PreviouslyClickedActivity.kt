package com.example.pass_task3a_the_medallists

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel

class PreviouslyClickedActivity : AppCompatActivity() {
    private lateinit var lastClicked: TextView


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        setContentView(R.layout.previously_clicked_activity)
        super.onCreate(savedInstanceState)

        lastClicked = findViewById(R.id.tvLastClicked)
        loadData()
    }


    @SuppressLint("SetTextI18n")
    private fun loadData() {
        val shared = getSharedPreferences("sharedPref", MODE_PRIVATE)
        val savedStringCountry = shared.getString("STRING_KEY_COUNTRY", null)
        val savedStringIOC = shared.getString("STRING_KEY_IOC", null)

        lastClicked.text = "The last country clicked was $savedStringCountry ($savedStringIOC)"
    }
}
