package com.piotrowski_kotwica.javalab;

public class Person {
    public int wiek;
    private double wkladWlasny;
    private double ratyInne;
    private double staleZobowiazania;
    public double miesiecznyDochod;

    public Person(){

    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        this.wiek = wiek;
    }

    public double getWkladWlasny() {
        return wkladWlasny;
    }

    public void setWkladWlasny(double wkladWlasny) {
        this.wkladWlasny = wkladWlasny;
    }

    public double getRatyInne() {
        return ratyInne;
    }

    public void setRatyInne(double ratyInne) {
        this.ratyInne = ratyInne;
    }

    public double getStaleZobowiazania() {
        return staleZobowiazania;
    }

    public void setStaleZobowiazania(double staleZobowiazania) {
        this.staleZobowiazania = staleZobowiazania;
    }

    public double getMiesiecznyDochod() {
        return miesiecznyDochod;
    }

    public void setMiesiecznyDochod(double miesiecznyDochod) {
        this.miesiecznyDochod = miesiecznyDochod;
    }

    @Override
    public String toString() {
        return "w wieku " + wiek +
                " lat/a, posiadającej stałe zobowiązania w wysokości " + staleZobowiazania +
                "zł, miesięczny dochód w wysokości " + miesiecznyDochod +
                "zł, oraz raty innych kredytów w wysokości " + ratyInne +
                "zł";
    }
}