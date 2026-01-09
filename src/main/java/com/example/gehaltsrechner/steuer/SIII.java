package com.example.gehaltsrechner.steuer;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;

public class SIII extends SteuerKlasseBasis {

    public SIII(BruttoGehalt bruttoGehalt, Kinder kinder) {
        super(0.10, bruttoGehalt,kinder);
    }

    public String toString(){
        return "SIII";
    }
}
