package com.example.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {
    public List<String> getBrands (String color){
        List<String> brands = new ArrayList<>();

        if(color.equals("light")){
            brands.add("Poker");
            brands.add("Aguila");
            brands.add("Club Colombia");
            brands.add("Costeña");

        }else if(color.equals("amber")){
            brands.add("3 Cordilleras");
            brands.add("Moonshine Amber Ale");
            brands.add("Bell's Amber Ale");
        }else if (color.equals("brown")){
            brands.add("Club Colombia Negra");
            brands.add("BBC");
            brands.add("Guinness Special Export");
        }else{
            brands.add("Guinness");
            brands.add("Club Colombia Negra");
            brands.add("Cerveza Colón Brown Ale");
        }
        return brands;
    }
}
