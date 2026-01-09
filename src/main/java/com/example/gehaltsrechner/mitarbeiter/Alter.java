package com.example.gehaltsrechner.mitarbeiter;

public class Alter {
    private final int age;

    public Alter(int age) {
        if(age < 0)throw new IllegalArgumentException("Alter darf nicht negativ sein");
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public boolean istUeberdreisig() {
        return age >= 30;
    }

    public double getBonusFaktor(double bonusUnter30, double bonusUeber30) {
        if (istUeberdreisig()) {
            return bonusUeber30;
        } else {
            return bonusUnter30;
        }
    }


}
