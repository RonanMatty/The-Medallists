package com.example.pass_task3a_the_medallists

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MyBottomSheetDialogFragment(private val gold: Int, private val silver: Int, private val bronze: Int, private val country: String, private val IOC: String) : BottomSheetDialogFragment() {


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.bottom_sheet_layout, container, false)
    }


    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvGold = view.findViewById<TextView>(R.id.tvGold)
        val tvSilver = view.findViewById<TextView>(R.id.tvSilver)
        val tvBronze = view.findViewById<TextView>(R.id.tvBronze)
        val tvCountry = view.findViewById<TextView>(R.id.tvCountry)
        val tvIOC = view.findViewById<TextView>(R.id.tvIOC)

        tvGold.text = "$gold gold medals"
        tvSilver.text = "$silver silver medals"
        tvBronze.text = "$bronze bronze medals"
        tvCountry.text = country
        tvIOC.text = IOC
    }
}