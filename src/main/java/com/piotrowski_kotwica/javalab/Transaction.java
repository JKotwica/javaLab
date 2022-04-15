package com.piotrowski_kotwica.javalab;

public class Transaction {
    private String nrKonta;
    private double kwota;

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
