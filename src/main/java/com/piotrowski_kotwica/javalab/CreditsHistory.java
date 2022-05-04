package com.piotrowski_kotwica.javalab;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CreditsHistory implements Serializable {
    private final String accountLogin;
    private final int creditNumber;
    private final int rataNumber;
    private final Double wartoscRaty;
    private final Date terminSplaty;

    final SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
    final DecimalFormat outputFormat = new DecimalFormat("0.00");

    public CreditsHistory(String accountLogin, int creditNumber, int rataNumber, Double wartoscRaty, Date terminSplaty) {
        this.accountLogin = accountLogin;
        this.creditNumber = creditNumber;
        this.rataNumber = rataNumber;
        this.wartoscRaty = wartoscRaty;
        this.terminSplaty = terminSplaty;
    }

    public String getAccountLogin() {
        return accountLogin;
    }

    public int getCreditNumber() {
        return creditNumber;
    }

    public int getRataNumber() {
        return rataNumber;
    }

    public Double getWartoscRaty() {
        return wartoscRaty;
    }

    public String showWartoscRaty() {
        return outputFormat.format(wartoscRaty);
    }

    public String getFormattedTerminSplaty() {
        //SimpleDateFormat pattern = new SimpleDateFormat("dd.MM.yyyy");
        return dateFormat.format(terminSplaty);
    }
}
