package com.example.gehaltsrechner.familienstand;

import com.example.gehaltsrechner.mitarbeiter.BruttoGehalt;
import com.example.gehaltsrechner.mitarbeiter.Kinder;
import com.example.gehaltsrechner.steuer.Steuerklasse;

public interface Familienstand  {
    public String toString();
    public Steuerklasse bestimmeSteuerklasse(Kinder kinder, BruttoGehalt brutto);
}
