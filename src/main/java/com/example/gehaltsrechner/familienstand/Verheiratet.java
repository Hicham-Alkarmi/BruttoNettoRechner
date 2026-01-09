package com.example.gehaltsrechner.familienstand;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;
import com.example.gehaltsrechner.steuer.SII;
import com.example.gehaltsrechner.steuer.SIII;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public class Verheiratet implements Familienstand {

    @Override
    public String toString() {
        return "verheiratet";
    }
    @Override
    public Steuerklasse bestimmeSteuerklasse(Kinder kinder, BruttoGehalt brutto){
         if(kinder.keineKinder()){
             return new SII(brutto, kinder) ;
         }
         return new SIII(brutto, kinder) ;
    }

}
