package com.example.gehaltsrechner.familienstand;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;
import com.example.gehaltsrechner.steuer.SI;
import com.example.gehaltsrechner.steuer.SII;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public class Ledig implements Familienstand {

    public String toString() {
        return "Ledig";
    }

    @Override
    public Steuerklasse bestimmeSteuerklasse(Kinder kinder, BruttoGehalt brutto) {
        return new SI(brutto, kinder) ;
    }

}
