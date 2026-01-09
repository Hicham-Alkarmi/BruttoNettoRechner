package com.example.gehaltsrechner.mitarbeiter;

public class Kinder {
    private  int kinder;

    public Kinder(int kinder) {
        setKinder(kinder);
    }
    public boolean keineKinder() {
        return kinder == 0;
    }
    public boolean einKind() {
        return kinder == 1;
    }

    public double kinderSteuerSatz(){
        if(keineKinder()){ return 0.15;}
        else if(einKind()){ return 0.10;}
        return 0.0;
    }

    public int getKinder() {
        return kinder;
    }

    public void setKinder(int kinder) {
        if (kinder < 0) throw new IllegalArgumentException("Anzahl der Kinder darf nicht negativ sein: " + kinder);
        this.kinder = kinder;
    }

}