package com.piotrowski_kotwica.javalab;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CreditsHistory implements Serializable {
    private String accountLogin;
    private int creditNumber;
    private Double wartoscRaty;
    private Date terminSplaty;

    SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
    public final DecimalFormat outputFormat = new DecimalFormat("0.00");

    public CreditsHistory(String accountLogin, int creditNumber, Double wartoscRaty, Date terminSplaty) {
        this.accountLogin = accountLogin;
        this.creditNumber = creditNumber;
        this.wartoscRaty = wartoscRaty;
        this.terminSplaty = terminSplaty;
    }

    public String getAccountLogin() {
        return accountLogin;
    }

    public void setAccountLogin(String accountLogin) {
        this.accountLogin = accountLogin;
    }

    public int getCreditNumber() {
        return creditNumber;
    }

    public void setCreditNumber(int creditNumber) {
        this.creditNumber = creditNumber;
    }

    public Double getWartoscRaty() {
        return wartoscRaty;
    }

    public String showWartoscRaty() {
        return outputFormat.format(wartoscRaty);
    }

    public void setWartoscRaty(Double wartoscRaty) {
        this.wartoscRaty = wartoscRaty;
    }

    public Date getTerminSplaty() {
        return terminSplaty;
    }

    public void setTerminSplaty(Date terminSplaty) {
        this.terminSplaty = terminSplaty;
    }

    /*@Override
    public String toString() {
        String terminSplatyString = dateFormat.format(terminSplaty);
        return "Rata kredytu numer: " + creditNumber + ". Wysokość raty: " + wartoscRaty + ". Termin spłaty: " + terminSplatyString;
    }*/
}
