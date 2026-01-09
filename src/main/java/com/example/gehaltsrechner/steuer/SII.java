package com.example.gehaltsrechner.steuer;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;

public class SII extends SteuerKlasseBasis {

    public SII(BruttoGehalt bruttoGehalt, Kinder kinder) {
        super(0.20, bruttoGehalt,kinder);
    }

    public String toString(){
        return "SII";
    }
}
