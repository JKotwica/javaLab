package com.piotrowski_kotwica.javalab;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Date;

public class OperationsHistory implements Serializable {
    private String accountLogin;
    // 0-wpłata z banku, 1-przelew wychodzący, 2-przelew przychodzący, 3-zmiana hasła, 4-zresetowanie hasła, 5-utworzenie konta, 6-wzięcie kredytu, 7-spłata raty
    private int operationType;
    private int operationNumber;
    private Date operationDate = new Date();

    // dla operacji: wpłata i przelewy
    private Double stanKontaPrzed;
    private Double kwota;
    private Double stanKontaPo;

    // dla przelewów
    private String numerKonta;

    // dla kredytów
    private int idKredytu;

    public final DecimalFormat outputFormat = new DecimalFormat("0.00");

    // konstruktor dla wpłaty
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
    }

    // konstruktor dla przelewów
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, String numerKonta) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.numerKonta = numerKonta;
    }

    // konstruktor dla resetu hasła, zmiany hasła, utworzenia konta
    OperationsHistory(String accountLogin, int operationType, int operationNumber) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
    }

    // konstruktor dla kredytów
    OperationsHistory(String accountLogin, int operationType, int operationNumber, Double stanKontaPrzed, Double kwota, Double stanKontaPo, int idKredytu) {
        this.accountLogin = accountLogin;
        this.operationType = operationType;
        this.operationNumber = operationNumber;
        this.stanKontaPrzed = stanKontaPrzed;
        this.kwota = kwota;
        this.stanKontaPo = stanKontaPo;
        this.idKredytu = idKredytu;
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
            case 0 -> "Wpłata. Wpłacono " + outputFormat.format(kwota) + ". Stan konta przed wpłatą: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po wpłacie: " + outputFormat.format(stanKontaPo);
            case 1 -> "Przelew wychodzący. Numer konta odbiorcy: " + numerKonta + ". Stan konta przed wykonaniem przelewu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po wykonaniu przelewu: " + outputFormat.format(stanKontaPo);
            case 2 -> "Przelew przychodzący. Numer konta nadawcy: " + numerKonta + ". Stan konta przed odebraniem przelewu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po odebraniu przelewu: " + outputFormat.format(stanKontaPo);
            case 3 -> "Zmieniono hasło";
            case 4 -> "Zresetowano hasło";
            case 5 -> "Utworzono konto";
            case 6 -> "Udzielono kredytu w wysokości " + outputFormat.format(kwota) + ". Stan konta przed udzieleniem kredytu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po udzieleniu kredytu: " + outputFormat.format(stanKontaPo);
            case 7 -> "Spłacono ratę kredytu numer " + idKredytu + " w wysokości " + outputFormat.format(kwota) + ". Stan konta przed spłatą raty: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po spłacie raty: " + outputFormat.format(stanKontaPo);
            default -> "";
        };
    }

    @Override
    public String toString() {
        return switch (operationType) {
            case 0 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Wpłata. Wpłacono " + outputFormat.format(kwota) + ". Stan konta przed wpłatą: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po wpłacie: " + outputFormat.format(stanKontaPo);
            case 1 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Przelew wychodzący. Numer konta odbiorcy: " + numerKonta + ". Stan konta przed wykonaniem przelewu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po wykonaniu przelewu: " + outputFormat.format(stanKontaPo);
            case 2 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Przelew przychodzący. Numer konta nadawcy: " + numerKonta + ". Stan konta przed odebraniem przelewu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po odebraniu przelewu: " + outputFormat.format(stanKontaPo);
            case 3 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Zmieniono hasło";
            case 4 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Zresetowano hasło";
            case 5 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Utworzono konto";
            case 6 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Udzielono kredytu w wysokości " + outputFormat.format(kwota) + ". Stan konta przed udzieleniem kredytu: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po udzieleniu kredytu: " + outputFormat.format(stanKontaPo);
            case 7 -> "Operacja numer: " + operationNumber + ". Data operacji: " + operationDate + ". Spłacono ratę kredytu numer " + idKredytu + " w wysokości " + outputFormat.format(kwota) + ". Stan konta przed spłatą raty: " + outputFormat.format(stanKontaPrzed) + ". Stan konta po spłacie raty: " + outputFormat.format(stanKontaPo);
            default -> "";
        };
    }
}
