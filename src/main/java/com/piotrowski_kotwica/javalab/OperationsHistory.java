package com.piotrowski_kotwica.javalab;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class OperationsHistory implements Serializable {
    // 0-wpłata z banku, 1-przelew wychodzący, 2-przelew przychodzący, 3-zmiana hasła, 4-zresetowanie hasła, 5-utworzenie konta, 6-wzięcie kredytu, 7-spłata raty
    private final int operationType;

    private final String accountLogin;
    private final int operationNumber;
    private final Date operationDate = new Date();

    // dla operacji: wpłata, przelewy i kredyty
    private Double stanKontaPrzed;
    private Double kwota;
    private Double stanKontaPo;
    private String waluta;

    // dla przelewów
    private String numerKonta;
    private String tytulPrzelewu;

    // dla kredytów
    private int idKredytu;
    private int numerRaty;

    final DecimalFormat outputFormat = new DecimalFormat("0.00");
    final SimpleDateFormat pattern = new SimpleDateFormat("dd.MM.yyyy HH:mm");

    // konstruktor dla wpłaty
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, String waluta) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.waluta = waluta;
    }

    // konstruktor dla przelewów
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, String numerKonta, String waluta, String tytulPrzelewu) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.numerKonta = numerKonta;
        this.waluta = waluta;
        this.tytulPrzelewu = tytulPrzelewu;
    }

    // konstruktor dla resetu hasła, zmiany hasła, utworzenia konta
    OperationsHistory(String accountLogin, int operationType, int operationNumber) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
    }

    // konstruktor dla udzielania kredytów
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, int idKredytu, String waluta) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.idKredytu = idKredytu;
        this.waluta = waluta;
    }

    // konstruktor dla spłaty raty kredytu
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, int idKredytu, int numerRaty, String waluta) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.idKredytu = idKredytu;
        this.numerRaty = numerRaty;
        this.waluta = waluta;
    }

    public String getWaluta() {
        return waluta;
    }

    public String getTytulPrzelewu() {
        return tytulPrzelewu;
    }

    public void setTytulPrzelewu(String tytulPrzelewu) {
        this.tytulPrzelewu = tytulPrzelewu;
    }

    public String getFormattedOperationDate() {
        return pattern.format(operationDate);
    }

    public int getOperationNumber() {
        return operationNumber;
    }

    public String getAccountLogin() {
        return accountLogin;
    }

    public int getOperationType() {
        return operationType;
    }

    public String showKwota() {
        return outputFormat.format(kwota);
    }

    public String getNumerKonta() {
        return numerKonta;
    }

    public String getOperationDesc() {
        return switch (operationType) {
            case 0 -> "Wpłata. Wpłacono " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed wpłatą: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wpłacie: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 1 -> "Przelew wychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Tytuł przelewu: " + tytulPrzelewu + ". Numer konta odbiorcy: " + numerKonta + ". Stan konta przed wykonaniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wykonaniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 2 -> "Przelew przychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Tytuł przelewu: " + tytulPrzelewu + ". Numer konta nadawcy: " + numerKonta + ". Stan konta przed odebraniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po odebraniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 3 -> "Zmieniono hasło";
            case 4 -> "Zresetowano hasło";
            case 5 -> "Utworzono konto";
            case 6 -> "Udzielono kredytu w wysokości: " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed udzieleniem kredytu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po udzieleniu kredytu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 7 -> "Spłacono ratę numer: " + numerRaty + " kredytu numer: " + idKredytu + " w wysokości: " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed spłatą raty: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po spłacie raty: " + outputFormat.format(stanKontaPo) + " " + waluta;
            default -> "";
        };
    }
}
