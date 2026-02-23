package com.example.peliculas

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet
import java.util.zip.Inflater

class PeliAdapter(private val context: Activity, private val arraylist: ArrayList<Peliculas>) :
    ArrayAdapter<Peliculas>(context, R.layout.item, arraylist) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {


        //return super.getView(position, convertView, parent)

        val inflater: LayoutInflater = LayoutInflater.from(context)
        val view: View = inflater.inflate(R.layout.item, null)
        view.findViewById<TextView>(R.id.itemNombre).text = arraylist[position].nombre.toString()
        view.findViewById<TextView>(R.id.itemAnio).text = arraylist[position].peliAnio.toString()
        view.findViewById<TextView>(R.id.itemGenero).text = arraylist[position].genero.toString()
        return view
    }
}