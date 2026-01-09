package com.example.gehaltsrechner.mitarbeiter;

import com.example.gehaltsrechner.abschluss.Bachelor;
import com.example.gehaltsrechner.abschluss.Master;
import com.example.gehaltsrechner.abschluss.MitarbeiterAbschluss;
import com.example.gehaltsrechner.familienstand.Familienstand;
import com.example.gehaltsrechner.familienstand.Ledig;
import com.example.gehaltsrechner.familienstand.Verheiratet;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public class MitarbeiterBuilder {

    private String name;
    private BruttoGehalt bruttoGehalt; //
    private double grundgehalt;
    private MitarbeiterAbschluss abschluss;
    private Alter alter;
    private Kinder kinder;
    private Steuerklasse steuerklasse;
    private Familienstand familienstand;

    public MitarbeiterBuilder name(String name) {
        this.name = name;
        return this;
    }
    public MitarbeiterBuilder alter(int alter) {
        this.alter = new Alter(alter);
        return this;
    }
    public MitarbeiterBuilder kinder(int k) {
        this.kinder = new Kinder(k);
        return this;
    }
    public MitarbeiterBuilder abschluss(String abschluss) {
        if (alter == null) {
            throw new IllegalStateException("Alter muss zuerst gesetzt werden!");
        }
        this.abschluss = abschluss.equalsIgnoreCase("Master") ? new Master(alter,"Master") : new Bachelor(alter,"Bachelor");
        return this;
    }
    public MitarbeiterBuilder grundgehalt(double grundgehalt) {
        this.grundgehalt = grundgehalt;
        return this;
    }
    public MitarbeiterBuilder familienstand(String familienstand) {
        this.familienstand = familienstand.equalsIgnoreCase("ledig") ? new Ledig() : new Verheiratet();
        return this;
    }

    public Mitarbeiter build() {
        if(alter == null || abschluss == null|| kinder == null|| name == null) {
            throw new IllegalStateException("Alle Pflichtfelder müssen gesetzt werden!");
        }
        this.bruttoGehalt = new BruttoGehalt(abschluss, grundgehalt);

       // this.steuerklasse = SteuerklasseFactory.create(steuerklasseNummer, bruttoGehalt, kinder);

        this.steuerklasse = familienstand.bestimmeSteuerklasse(kinder,bruttoGehalt);


        return new Mitarbeiter(name,bruttoGehalt,abschluss,alter,kinder,familienstand,steuerklasse);
    }

}
