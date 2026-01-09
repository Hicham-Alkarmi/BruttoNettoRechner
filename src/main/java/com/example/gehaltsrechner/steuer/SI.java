package com.example.gehaltsrechner.steuer;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;

public class SI extends SteuerKlasseBasis {

    public SI(BruttoGehalt bruttoGehalt, Kinder kinder) {

        super(0.30, bruttoGehalt,kinder);
    }
    public String toString(){
        return "SI";
    }

}

