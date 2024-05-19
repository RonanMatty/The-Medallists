package com.example.pass_task3a_the_medallists

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity: AppCompatActivity(), PassCountryIOC {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val list = mutableListOf<Medallists>()
        resources.openRawResource(R.raw.medallists).bufferedReader()
            .forEachLine {
                val temp = it.split(",")
                list.add(Medallists(temp[0], temp[1], temp[2].toInt(), temp[3].toInt(), temp[4].toInt(), temp[5].toInt()))
            }
        val pass = this as PassCountryIOC
        val recyclerView = findViewById<RecyclerView>(R.id.rvMedallists)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = MedallistsAdapter(list, pass)
    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.save_menu, menu)
        return true
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_save -> {
                val intent = Intent(this, PreviouslyClickedActivity::class.java)
                startActivity(intent)
            }
        }
        return super.onOptionsItemSelected(item)
    }


    override fun passOnClick(country: String, IOC: String) {
            val shared = getSharedPreferences("sharedPref", MODE_PRIVATE)
            val editor = shared.edit()
            editor.apply {
                putString("STRING_KEY_COUNTRY", country)
                putString("STRING_KEY_IOC", IOC)
            }.apply()
    }
}

