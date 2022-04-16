package com.piotrowski_kotwica.javalab;

import java.io.Serializable;

public class WalutaConverter implements Serializable {
    private Double PLNtoEUR = 0.22;
    private Double PLNtoUSD = 0.23;
    private Double EURtoPLN = 4.63;
    private Double EURtoUSD = 1.08;
    private Double USDtoPLN = 4.28;
    private Double USDtoEUR = 0.92;

    public Double getPLNtoEUR() {
        return PLNtoEUR;
    }

    public void setPLNtoEUR(Double PLNtoEUR) {
        this.PLNtoEUR = PLNtoEUR;
    }

    public Double getPLNtoUSD() {
        return PLNtoUSD;
    }

    public void setPLNtoUSD(Double PLNtoUSD) {
        this.PLNtoUSD = PLNtoUSD;
    }

    public Double getEURtoPLN() {
        return EURtoPLN;
    }

    public void setEURtoPLN(Double EURtoPLN) {
        this.EURtoPLN = EURtoPLN;
    }

    public Double getEURtoUSD() {
        return EURtoUSD;
    }

    public void setEURtoUSD(Double EURtoUSD) {
        this.EURtoUSD = EURtoUSD;
    }

    public Double getUSDtoPLN() {
        return USDtoPLN;
    }

    public void setUSDtoPLN(Double USDtoPLN) {
        this.USDtoPLN = USDtoPLN;
    }

    public Double getUSDtoEUR() {
        return USDtoEUR;
    }

    public void setUSDtoEUR(Double USDtoEUR) {
        this.USDtoEUR = USDtoEUR;
    }

    public Double convertWalutaToAnother(int waluta1, Double toConvert, int waluta2) {

        if (waluta1 == 0) {
            return switch (waluta2) {
                case 1 -> toConvert * PLNtoEUR;
                case 2 -> toConvert * PLNtoUSD;
                default -> toConvert;
            };
        } else if (waluta1 == 1) {
            return switch (waluta2) {
                case 0 -> toConvert * EURtoPLN;
                case 2 -> toConvert * EURtoUSD;
                default -> toConvert;
            };
        } else if (waluta1 == 2) {
            return switch (waluta2) {
                case 0 -> toConvert * USDtoPLN;
                case 1 -> toConvert * USDtoEUR;
                default -> toConvert;
            };
        }

        return toConvert;
    }
}
