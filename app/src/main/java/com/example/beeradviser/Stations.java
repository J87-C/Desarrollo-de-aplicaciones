package com.example.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class Stations {
    public List<String> getStations(String zone) {
        List<String> stations = new ArrayList<>();
        if(zone.equals("Caribe")){
            stations.add("Terpel Cartagena");
            stations.add("Primax Barranquilla");
            stations.add("Eds Santa Marta");

        } else if(zone.equals("Andina")){
            stations.add("Terpel Bogotá");
            stations.add("Primax Medellín");
            stations.add("Biomax Tunja");

        } else if(zone.equals("Pacífica")){
            stations.add("Terpel Cali");
            stations.add("Primax Buenaventura");

        } else if(zone.equals("Orinoquía")){
            stations.add("Terpel Villavicencio");

        } else {
            stations.add("Terpel Leticia");
        }

        return stations;
    }
}
