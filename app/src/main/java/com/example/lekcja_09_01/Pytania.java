package com.example.lekcja_09_01;
public class Pytania {
    private String tresc;
    private boolean odpowiedz;
    private int idZdjecia;

    public Pytania(String tresc, boolean odpowiedz, int idZdjecia) {
        this.tresc = tresc;
        this.odpowiedz = odpowiedz;
        this.idZdjecia = idZdjecia;
    }

    public String getTresc() {
        return tresc;
    }

    public void setTresc(String tresc) {
        this.tresc = tresc;
    }

    public boolean isOdpowiedz() {
        return odpowiedz;
    }

    public void setOdpowiedz(boolean odpowiedz) {
        this.odpowiedz = odpowiedz;
    }

    public int getIdZdjecia() {
        return idZdjecia;
    }

    public void setIdZdjecia(int idZdjecia) {
        this.idZdjecia = idZdjecia;
    }
}
