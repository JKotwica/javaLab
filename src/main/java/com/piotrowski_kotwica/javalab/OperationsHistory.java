package com.piotrowski_kotwica.javalab;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Date;

public class OperationsHistory implements Serializable {
    // 0-wpłata z banku, 1-przelew wychodzący, 2-przelew przychodzący, 3-zmiana hasła, 4-zresetowanie hasła, 5-utworzenie konta, 6-wzięcie kredytu, 7-spłata raty
    private int operationType;

    private String accountLogin;
    private int operationNumber;
    private Date operationDate = new Date();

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

    public final DecimalFormat outputFormat = new DecimalFormat("0.00");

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

    // konstruktor dla kredytów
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

    public String getWaluta() {
        return waluta;
    }

    public String getTytulPrzelewu() {
        return tytulPrzelewu;
    }

    public void setTytulPrzelewu(String tytulPrzelewu) {
        this.tytulPrzelewu = tytulPrzelewu;
    }

    public int getIdKredytu() {
        return idKredytu;
    }

    public void setIdKredytu(int idKredytu) {
        this.idKredytu = idKredytu;
    }

    public Date getOperationDate() {
        return operationDate;
    }

    public void setOperationDate(Date operationDate) {
        this.operationDate = operationDate;
    }

    public int getOperationNumber() {
        return operationNumber;
    }

    public void setOperationNumber(int operationNumber) {
        this.operationNumber = operationNumber;
    }

    public String getAccountLogin() {
        return accountLogin;
    }

    public void setAccountLogin(String accountLogin) {
        this.accountLogin = accountLogin;
    }

    public int getOperationType() {
        return operationType;
    }

    public void setOperationType(int operationType) {
        this.operationType = operationType;
    }

    public Double getStanKontaPrzed() {
        return stanKontaPrzed;
    }

    public void setStanKontaPrzed(Double stanKontaPrzed) {
        this.stanKontaPrzed = stanKontaPrzed;
    }

    public Double getKwota() {
        return kwota;
    }

    public String showKwota() {
        return outputFormat.format(kwota);
    }

    public void setKwota(Double kwota) {
        this.kwota = kwota;
    }

    public Double getStanKontaPo() {
        return stanKontaPo;
    }

    public void setStanKontaPo(Double stanKontaPo) {
        this.stanKontaPo = stanKontaPo;
    }

    public String getNumerKonta() {
        return numerKonta;
    }

    public void setNumerKonta(String numerKonta) {
        this.numerKonta = numerKonta;
    }

    public String getOperationDesc() {
        return switch (operationType) {
            case 0 -> "Wpłata. Wpłacono " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed wpłatą: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wpłacie: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 1 -> "Przelew wychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Tytuł przelewu: " + tytulPrzelewu + ". Numer konta odbiorcy: " + numerKonta + ". Stan konta przed wykonaniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wykonaniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 2 -> "Przelew przychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Tytuł przelewu: " + tytulPrzelewu + ". Numer konta nadawcy: " + numerKonta + ". Stan konta przed odebraniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po odebraniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 3 -> "Zmieniono hasło";
            case 4 -> "Zresetowano hasło";
            case 5 -> "Utworzono konto";
            case 6 -> "Udzielono kredytu w wysokości " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed udzieleniem kredytu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po udzieleniu kredytu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 7 -> "Spłacono ratę kredytu numer " + idKredytu + " w wysokości " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed spłatą raty: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po spłacie raty: " + outputFormat.format(stanKontaPo) + " " + waluta;
            default -> "";
        };
    }

    /*@Override
    public String toString() {
        return switch (operationType) {
            case 0 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Wpłata. Wpłacono " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed wpłatą: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wpłacie: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 1 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Przelew wychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Numer konta odbiorcy: " + numerKonta + ". Stan konta przed wykonaniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po wykonaniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 2 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Przelew przychodzący. Kwota: " + outputFormat.format(kwota) + " " + waluta + ". Numer konta nadawcy: " + numerKonta + ". Stan konta przed odebraniem przelewu: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po odebraniu przelewu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 3 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Zmieniono hasło";
            case 4 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Zresetowano hasło";
            case 5 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Utworzono konto";
            case 6 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Udzielono kredytu w wysokości " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed udzieleniem kredytu: " + outputFormat.format(stanKontaPrzed) + " " + waluta +  ". Stan konta po udzieleniu kredytu: " + outputFormat.format(stanKontaPo) + " " + waluta;
            case 7 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Spłacono ratę kredytu numer " + idKredytu + " w wysokości " + outputFormat.format(kwota) + " " + waluta + ". Stan konta przed spłatą raty: " + outputFormat.format(stanKontaPrzed) + " " + waluta + ". Stan konta po spłacie raty: " + outputFormat.format(stanKontaPo) + " " + waluta;
            default -> "";
        };
    }*/
}
