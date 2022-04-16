package com.piotrowski_kotwica.javalab;

public class Transaction {
    private String nrKonta;
    private double kwota;
    private int waluta;
    private String walutaName;

    public boolean isSucceed;
    // potrzebne będzie przy walidacji
    public String errorText;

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
            case 3 -> "USD";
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

    public boolean validadateKwota() {
        if(this.getKwota() > 0) {
            return true;
        } else {
            this.isSucceed = false;
            return false;
        }
    }

    public boolean checkAccountState(Double senderClientState) {

        if(senderClientState < this.getKwota()) {
            return false;
        } else {
            return true;
        }
    }
}
