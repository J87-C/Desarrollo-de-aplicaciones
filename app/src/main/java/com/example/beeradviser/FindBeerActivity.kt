package com.example.beeradviser

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.TextView
import android.widget.Spinner

class FindBeerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_find_beer)
    }

    fun onClickFindBeer(view: View) {
        val brands = findViewById<TextView>(R.id.brands)
        val color = findViewById<Spinner>(R.id.color)

        val beerType = color.selectedItem.toString()

        val expert = BeerExpert()
        val brandList = expert.getBrands(beerType)

        val newList = brandList.joinToString("\n")
        brands.text = newList

    }
}


