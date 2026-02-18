package com.example.beeradviser

import android.os.Bundle
import android.view.View
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FindStationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_find_stations)
    }

    fun onClickFindStation(view: View) {

        val stationsText = findViewById<TextView>(R.id.stations)
        val zone = findViewById<Spinner>(R.id.zone)

        val selectedZone = zone.selectedItem.toString()

        val stations = Stations()
        val stationList = stations.getStations(selectedZone)

        val formattedStations = stationList.joinToString(separator = "\n")
        stationsText.text = formattedStations
    }
}
