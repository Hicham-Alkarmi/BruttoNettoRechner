package com.example.gehaltsrechner.mitarbeiter;

import com.example.gehaltsrechner.abschluss.MitarbeiterAbschluss;
import com.example.gehaltsrechner.familienstand.Familienstand;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public class Mitarbeiter {
    private String name;
    private BruttoGehalt bruttoGehalt;
    private MitarbeiterAbschluss abschluss;
    private Alter alter;
    private Kinder kinder;
    private Steuerklasse steuerklasse;
    private  Familienstand familienstand;

    public Mitarbeiter(String name , BruttoGehalt bruttoGehalt, MitarbeiterAbschluss abschluss, Alter alter, Kinder kinder,Familienstand familienstand, Steuerklasse steuerklasse) {
        this.name = name;
        this.bruttoGehalt = bruttoGehalt;
        this.abschluss = abschluss;
        this.alter = alter;
        this.kinder = kinder;
        this.familienstand = familienstand;
        this.steuerklasse = steuerklasse;
    }

    public double getBrutto() {
        return bruttoGehalt.getGesamtBruttoGehalt();
    }

    public String getName() {
        return name;
    }
    public MitarbeiterAbschluss getAbschluss() {
        return abschluss;
    }
    public Alter getAlter() {
        return alter;
    }
    public Kinder getKinder() {
        return kinder;
    }
    public BruttoGehalt getBruttoGehalt() {
        return bruttoGehalt;
    }
    public double getgrundgehalt(){
        return bruttoGehalt.getGrundgehalt();
    }
    public Steuerklasse getSteuerklasse() {
        return steuerklasse;
    }
    public double getNetto(){
        if(steuerklasse != null){
            return steuerklasse.nettoRechner();
        }
        return 0.0;
    }
    public String getFamilienstand() {
        return familienstand.toString();
    }

}

