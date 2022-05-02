package com.piotrowski_kotwica.javalab;

public class Transaction {
    private String nrKonta;
    private double kwota;
    private int waluta;
    private String walutaName;
    private String tytulPrzelewu;

    public boolean isSucceed;
    // potrzebne przy walidacji
    public String errorText;


    public String getTytulPrzelewu() {
        return tytulPrzelewu;
    }

    public void setTytulPrzelewu(String tytulPrzelewu) {
        this.tytulPrzelewu = tytulPrzelewu;
    }

    public double getKwota() {
        return kwota;
    }

    public void setKwota(double kwota) {
        this.kwota = kwota;
    }

    public String getNrKonta() {
        return nrKonta;
    }

    public void setNrKonta(String nrKonta) {
        this.nrKonta = nrKonta;
    }

    public int getWaluta() {
        return waluta;
    }

    public int setWaluta(int waluta) {
        this.waluta = waluta;

        walutaName = switch (waluta) {
            case 0 -> "PLN";
            case 1 -> "EUR";
            case 2 -> "USD";
            default -> "";
        };

        return waluta;
    }

    public String getWalutaName() {
        return walutaName;
    }

    public void setWalutaName(String walutaName) {
        this.walutaName = walutaName;
    }

    public boolean validateKwota() {
        if(this.getKwota() >= 10 && this.getKwota() <= 50000) {
            return true;
        } else if(this.getKwota() <= 0) {
            this.errorText = "Podaj poprawną kwotę";
        } else if(this.getKwota() < 10) {
            this.errorText = "Minimalna kwota transakcji wynosi 10";
        } else if(this.getKwota() > 50000) {
            this.errorText = "Maksymalna możliwa kwota transakcji wynosi 50 000";
        }

        this.isSucceed = false;
        return false;
    }

    public boolean checkAccountState(Double senderClientState) {

        if(senderClientState < this.getKwota()) {
            return false;
        } else {
            return true;
        }
    }
}
