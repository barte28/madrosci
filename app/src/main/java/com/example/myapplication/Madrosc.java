package com.example.myapplication;

public class Madrosc {
    private String tekst;
    private int czyPrawda;

    public Madrosc(String tekst, int czyPrawda) {
        this.tekst = tekst;
        this.czyPrawda = czyPrawda;
    }

    public void zwiekszLicznikPrawdy(){
        czyPrawda++;
    }

    public String getTekst() {
        return tekst;
    }

    public void setTekst(String tekst) {
        this.tekst = tekst;
    }

    public int getCzyPrawda() {
        return czyPrawda;
    }

    public void setCzyPrawda(int czyPrawda) {
        this.czyPrawda = czyPrawda;
    }
}
