package com.example.gehaltsrechner.mitarbeiter;

import com.example.gehaltsrechner.abschluss.MitarbeiterAbschluss;

public class BruttoGehalt {
    private MitarbeiterAbschluss abschluss;
    private  double grundgehalt;


    public BruttoGehalt(MitarbeiterAbschluss abschluss,double grundgehalt) {
        this.abschluss = abschluss;
        this.grundgehalt =grundgehalt;

    }
    public double getGrundgehalt() {
        return grundgehalt;
    }

    public double getGesamtBruttoGehalt(){

        double abschlussBonus = abschluss.getBonus() * grundgehalt;
        double gesamtBrutto = (grundgehalt + abschlussBonus);
        return gesamtBrutto;
    }
}

