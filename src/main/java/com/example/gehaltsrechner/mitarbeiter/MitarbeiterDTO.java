package com.example.gehaltsrechner.mitarbeiter;

import com.example.gehaltsrechner.familienstand.Familienstand;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public class MitarbeiterDTO {
    private String name;
    private Alter alter;
    private Kinder kinder;
    private String abschluss;
    private double brutto;
    private double netto;
    private Steuerklasse steuerklasse;
    private Familienstand familienstand;

    public MitarbeiterDTO(String name, Alter alter, Kinder kinder, String abschluss , Familienstand familienstand,Steuerklasse steuerklasse, double brutto, double netto) {
        this.name = name;
        this.alter = alter;
        this.kinder = kinder;
        this.abschluss = abschluss;
        this.familienstand = familienstand;
        this.steuerklasse = steuerklasse;
        this.brutto = brutto;
        this.netto = netto;

    }

    public String getName() {
        return name;
    }
    public Alter getAlter() {
        return alter;
    }
    public Familienstand getFamilienstand() {
        return familienstand;
    }
    public Kinder getKinder() {
        return kinder;
    }
    public Steuerklasse getSteuerklasse() {
        return steuerklasse;
    }
    public String getAbschluss() {
        return abschluss;
    }
    public double getBrutto() {
        return brutto;
    }
    public double getNetto() {
        return netto;
    }


}
