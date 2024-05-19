package com.example.pass_task3a_the_medallists

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

interface PassCountryIOC {


    fun passOnClick(country: String, IOC: String)
}

class MedallistsAdapter(private var list: List<Medallists>, private val clickSave: PassCountryIOC): RecyclerView.Adapter<MedallistsAdapter.ViewHolder>() {


    inner class ViewHolder(val v: View): RecyclerView.ViewHolder(v) {

        val tvCountry: TextView = v.findViewById(R.id.tvCountry)
        val tvIOC: TextView = v.findViewById(R.id.tvIOC)
        val tvTimes: TextView = v.findViewById(R.id.tvTimes)
        var cvOlympics: CardView = v.findViewById(R.id.cvOlympics)


        init {
            v.setOnClickListener {
                Toast.makeText(v.context, "${tvCountry.text} has won ${list[adapterPosition].gold} gold medals", Toast.LENGTH_SHORT).show()
                clickSave.passOnClick(list[adapterPosition].country, list[adapterPosition].ioc)
            }

            v.setOnLongClickListener {
                val bottomSheetFragment = MyBottomSheetDialogFragment(list[adapterPosition].gold, list[adapterPosition].silver, list[adapterPosition].bronze, list[adapterPosition].country, list[adapterPosition].ioc)
                bottomSheetFragment.show((v.context as AppCompatActivity).supportFragmentManager, bottomSheetFragment.tag)
                true
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.medallists_layout, parent, false)
        return ViewHolder(v)
    }


    override fun getItemCount(): Int {
        return list.size
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.tvCountry.text = list[position].country
        holder.tvIOC.text = list[position].ioc
        holder.tvTimes.text = list[position].times.toString()

        if (list[position].gold >= 20) {
            holder.cvOlympics.setBackgroundColor(ContextCompat.getColor(holder.v.context, R.color.burlyWood))
        }
        else {
            holder.cvOlympics.setBackgroundColor(ContextCompat.getColor(holder.v.context, R.color.white))
        }
    }
}