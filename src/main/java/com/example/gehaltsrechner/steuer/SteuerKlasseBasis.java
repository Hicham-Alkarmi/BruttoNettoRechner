package com.example.gehaltsrechner.steuer;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;

public abstract class SteuerKlasseBasis implements Steuerklasse {
    private final double einkommenssteuersatz ;
    private BruttoGehalt bruttoGehalt;
    private Kinder kinder;

    public SteuerKlasseBasis(double steuersatz ,BruttoGehalt bruttoGehalt, Kinder kinder) {
        this.einkommenssteuersatz = steuersatz;
        this.bruttoGehalt = bruttoGehalt;
        this.kinder = kinder;
    }

    @Override
    public double nettoRechner() {
        if (bruttoGehalt.getGesamtBruttoGehalt()< 0) throw new IllegalArgumentException("Gehalt darf nicht negativ sein");

        double Steuerbetrag = bruttoGehalt.getGesamtBruttoGehalt() * (einkommenssteuersatz+ kinderSteuer());
        double netto =  bruttoGehalt.getGesamtBruttoGehalt() - Steuerbetrag;
        return   Math.round(netto* 100) / 100.0;
    }
    public double kinderSteuer(){
        return kinder.kinderSteuerSatz();
    }
    public String getSteuerklasse(){
        return toString();
    }


}

