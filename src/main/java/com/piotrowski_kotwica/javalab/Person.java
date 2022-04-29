package com.piotrowski_kotwica.javalab;

import org.springframework.format.annotation.DateTimeFormat;
import org.thymeleaf.util.StringUtils;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.piotrowski_kotwica.javalab.JavaLabApplication.clients;

public class Person implements Serializable {
    private String imie;
    private String nazwisko;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dataUrodzenia;
    private String pesel;
    private String miasto;
    private String ulica;
    private String nrDomu;
    private String nrMieszkania;

    private String nrKonta;

    private int personOperationIterator = 0;
    private int personCreditsIterator = 0;

    private int waluta = 0;
    private double stanKonta;
    private double pozostaloDoSplaty;

    private String errorText;

    private String login;
    private String password;

    public final DecimalFormat outputFormat = new DecimalFormat("0.00");

    public int getPersonOperationIterator() {
        return personOperationIterator;
    }

    public void setPersonOperationIterator(int personOperationIterator) {
        this.personOperationIterator = personOperationIterator;
    }

    public int getPersonCreditsIterator() {
        return personCreditsIterator;
    }

    public void setPersonCreditsIterator(int personCreditsIterator) {
        this.personCreditsIterator = personCreditsIterator;
    }

    public double getPozostaloDoSplaty() {
        return pozostaloDoSplaty;
    }

    public void setPozostaloDoSplaty(double pozostaloDoSplaty) {
        this.pozostaloDoSplaty = pozostaloDoSplaty;
    }

    public String getNrKonta() {
        return nrKonta;
    }

    public void setNrKonta(String nrKonta) {
        this.nrKonta = nrKonta;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isOk() {
        return isOk;
    }

    public void setOk(boolean ok) {
        isOk = ok;
    }

    private boolean isOk = false;

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public Date getDataUrodzenia() {
        return dataUrodzenia;
    }

    public void setDataUrodzenia(Date dataUrodzenia) {
        this.dataUrodzenia = dataUrodzenia;
    }

    public String getPesel() {
        return pesel;
    }

    public void setPesel(String pesel) {
        this.pesel = pesel;
    }

    public String getMiasto() {
        return miasto;
    }

    public void setMiasto(String miasto) {
        this.miasto = miasto;
    }

    public String getUlica() {
        return ulica;
    }

    public void setUlica(String ulica) {
        this.ulica = ulica;
    }

    public String getNrDomu() {
        return nrDomu;
    }

    public void setNrDomu(String nrDomu) {
        this.nrDomu = nrDomu;
    }

    public String getNrMieszkania() {
        return nrMieszkania;
    }

    public void setNrMieszkania(String nrMieszkania) {
        this.nrMieszkania = nrMieszkania;
    }

    public double getStanKonta() {
        return stanKonta;
    }

    public void setStanKonta(double stanKonta) {
        this.stanKonta = stanKonta;
    }

    public String getErrorText() {
        return errorText;
    }

    public void setErrorText(String errorText) {
        this.errorText = errorText;
    }

    public int getWaluta() {
        return waluta;
    }

    public void setWaluta(int waluta) {
        this.waluta = waluta;
    }

    public String getWalutaName() {
        return switch (waluta) {
            case 0 -> "PLN";
            case 1 -> "EUR";
            case 2 -> "USD";
            default -> "";
        };
    }

    public boolean validatePerson() {

        if(imie.length()<2 || imie.matches(".*[0-9].*")) {
            errorText = "Należy podać prawidłowe imię";
            return false;
        }
        if(nazwisko.length()<3 || nazwisko.matches(".*[0-9].*")) {
            errorText = "Należy podać prawidłowe nazwisko";
            return false;
        }
        if(dataUrodzenia == null) {
            errorText = "Należy podać datę urodzenia";
            return false;
        }
        if(!pesel.matches("([0-9]{11})")) {
            errorText = "Należy podać prawidłowy PESEL";
            return false;
        }

        // wyciągnięcie składowych daty urodzenia z podanego numeru PESEL
        int yearFromPesel = Integer.parseInt(pesel.substring(0, 2));
        int monthFromPesel = Integer.parseInt(pesel.substring(2, 4));
        int dayFromPesel = Integer.parseInt(pesel.substring(4, 6));
        if(monthFromPesel > 12) {
            yearFromPesel += 2000;
            monthFromPesel -= 20;
        } else {
            yearFromPesel += 1900;
        }

        // wyciągnięcie składowych daty urodzenia z podanej daty
        Calendar dateValidation = Calendar.getInstance();
        dateValidation.setTime(dataUrodzenia);
        int yearFromDate = dateValidation.get(Calendar.YEAR);
        int monthFromDate = dateValidation.get(Calendar.MONTH) + 1;
        int dayFromDate = dateValidation.get(Calendar.DAY_OF_MONTH);

        // walidacja zgodności podanej daty urodzenia z numerem PESEL
        if(yearFromPesel != yearFromDate || monthFromPesel != monthFromDate || dayFromPesel != dayFromDate) {
            errorText = "Podana data urodzenia nie zgadza się z podanym numerem PESEL";
            return false;
        }

        long dateDifference = System.currentTimeMillis() - dataUrodzenia.getTime();
        Calendar tempCal = Calendar.getInstance();
        tempCal.setTimeInMillis(dateDifference);
        int years = tempCal.get(Calendar.YEAR) - 1970;

        if (years < 18) {
            errorText = "Za młody wiek na założenie konta";
            return false;
        }
        if (years > 100) {
            errorText = "Należy podać prawidłowy wiek";
            return false;
        }

        if(miasto.isEmpty() || miasto.matches(".*[0-9].*")) {
            errorText = "Należy podać prawidłową nazwę miasta";
            return false;
        }

        if(ulica.isEmpty()) {
            errorText = "Należy podać prawidłową nazwę ulicy";
            return false;
        }

        if(!nrDomu.matches("([1-9][0-9]{0,2}(?:[A-Z])?)")) {
            errorText = "Należy podać prawidłowy numer domu";
            return false;
        }

        if(!nrMieszkania.isEmpty() && !nrMieszkania.matches("([1-9][0-9]{0,2}(?:[A-Z])?)")) {
            errorText = "Należy podać prawidłowy numer mieszkania";
            return false;
        }

        return true;
    }

    private boolean searchForDuplicatedLogin(String toCompare) {
        for (Person client : clients) {
            if (Objects.equals(toCompare, client.getLogin())) {
                return false;
            }
        }

        return true;
    }

    private boolean searchForDuplicatedNrKonta(String toCompare) {
        for (Person client : clients) {
            if (Objects.equals(toCompare, client.getNrKonta())) {
                return false;
            }
        }

        return true;
    }

    public void generateLogin() {
        Random rand = new Random();
        String tempLogin = "";

        do {
            StringBuffer loginBuffer = new StringBuffer();
            loginBuffer.append("client");
            loginBuffer.append(rand.nextInt(9000) + 1000);
            tempLogin = loginBuffer.toString();
        } while(!searchForDuplicatedLogin(tempLogin));

        login = tempLogin;
    }

    public void generateAccountNumber() {
        Random rand = new Random();
        String tempAccountNumber = "";

        do {
            StringBuilder accountNumberBuf = new StringBuilder();
            for(int i = 0; i < 26; i++) {
                accountNumberBuf.append(rand.nextInt(10));
            }
            tempAccountNumber = accountNumberBuf.toString();
        } while(!searchForDuplicatedNrKonta(tempAccountNumber));

        nrKonta = tempAccountNumber;
    }

    public void generatePass() {
        Random rand = new Random();

        String charset = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        int passwordLength = 8;
        StringBuilder buffer = new StringBuilder(passwordLength);
        for(int i = 0; i < passwordLength; i++) {
            buffer.append(charset.charAt(rand.nextInt(charset.length())));
        }
        password = buffer.toString();
    }

    public String getAdres() {
        if(nrMieszkania != null) {
            return miasto + ", ul. " + ulica + " " + nrDomu + "/" + nrMieszkania;
        }

        return miasto + ", ul. " + ulica + " " + nrDomu;
    }

    public String getFormattedBirthDate() {
        SimpleDateFormat pattern = new SimpleDateFormat("dd.MM.yyyy");
        return pattern.format(dataUrodzenia);
    }
}