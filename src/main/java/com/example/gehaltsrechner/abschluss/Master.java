package com.example.gehaltsrechner.abschluss;


import com.example.gehaltsrechner.mitarbeiter.Alter;

public class Master implements MitarbeiterAbschluss{
    private Alter alter;
    private String abschluss;

    public Master(Alter alter, String abschluss) {
        this.abschluss = abschluss;
        this.alter = alter;
    }

    @Override
    public double getBonus() {
        return alter.getBonusFaktor(0.15,0.2);
    }

    @Override
    public String getAbschluss() {
        return abschluss;
    }
}