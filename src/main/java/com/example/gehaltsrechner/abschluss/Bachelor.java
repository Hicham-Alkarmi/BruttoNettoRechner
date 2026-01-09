package com.example.gehaltsrechner.abschluss;


import com.example.gehaltsrechner.mitarbeiter.Alter;

public class Bachelor implements MitarbeiterAbschluss {
    private Alter alter;
    private String abschluss ;

    public Bachelor(Alter alter, String abschluss) {
        this.alter = alter;
        this.abschluss = abschluss;
    }


    @Override
    public double getBonus() {
        return alter.getBonusFaktor(0.05,0.1);
    }

    @Override
    public String getAbschluss() {
        return abschluss;
    }
}
