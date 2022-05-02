package com.piotrowski_kotwica.javalab;

import java.text.DecimalFormat;

public class GrantCredit {
    private boolean publicCalculation = false;
    private int wiek;
    private int okresSplaty;
    private double wkladWlasny;
    private double oprocentowanie;
    private double ratyInne;
    private double staleZobowiazania;
    private double miesiecznyDochod;
    private double maksymalnaKwotaKredytu;

    private double wnioskowanaKwota;
    private double percentageRisk;

    private int walutaKlienta;
    private int iloscRat;
    private Double wysokoscRaty;

    private boolean isErr = false;
    private String errorText;

    public final DecimalFormat outputFormat = new DecimalFormat("0.00");

    public GrantCredit(){

    }

    public void setWalutaKlienta(int walutaKlienta) {
        this.walutaKlienta = walutaKlienta;
    }

    public int getIloscRat() {
        return iloscRat;
    }

    public void setIloscRat(int iloscRat) {
        this.iloscRat = iloscRat;
    }

    public Double getWysokoscRaty() {
        return wysokoscRaty;
    }

    public void setWysokoscRaty(Double wysokoscRaty) {
        this.wysokoscRaty = wysokoscRaty;
    }

    public boolean isPublicCalculation() {
        return publicCalculation;
    }

    public void setPublicCalculation(boolean publicCalculation) {
        this.publicCalculation = publicCalculation;
    }

    public double getWnioskowanaKwota() {
        return wnioskowanaKwota;
    }

    public void setWnioskowanaKwota(double wnioskowanaKwota) {
        this.wnioskowanaKwota = wnioskowanaKwota;
    }

    public double getPercentageRisk() {
        return percentageRisk;
    }

    public void setPercentageRisk(double percentageRisk) {
        this.percentageRisk = percentageRisk;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        this.wiek = wiek;
    }

    public int getOkresSplaty() {
        return okresSplaty;
    }

    public void setOkresSplaty(int okresSplaty) {
        this.okresSplaty = okresSplaty;
    }

    public double getWkladWlasny() {
        return wkladWlasny;
    }

    public void setWkladWlasny(double wkladWlasny) {
        this.wkladWlasny = wkladWlasny;
    }

    public double getOprocentowanie() {
        return oprocentowanie;
    }

    public void setOprocentowanie(double oprocentowanie) {
        this.oprocentowanie = oprocentowanie;
    }

    public double getRatyInne() {
        return ratyInne;
    }

    public void setRatyInne(double ratyInne) {
        WalutaConverter converter = new WalutaConverter();
        this.ratyInne = converter.convertWalutaToAnother(walutaKlienta, ratyInne, 0);
    }

    public double getStaleZobowiazania() {
        return staleZobowiazania;
    }

    public void setStaleZobowiazania(double staleZobowiazania) {
        this.staleZobowiazania = staleZobowiazania;
    }

    public double getMiesiecznyDochod() {
        return miesiecznyDochod;
    }

    public void setMiesiecznyDochod(double miesiecznyDochod) {
        this.miesiecznyDochod = miesiecznyDochod;
    }

    public boolean isErr() {
        return isErr;
    }

    public String getErrorText() {
        return errorText;
    }

    public boolean calculate() {
        isErr = false;

        // walidacja wieku służy obliczaniu zdolności kredytowej w kalkulatorze dostępnym dla każdego na głównej stronie banku
        // podczas wyliczania zdolności kredytowej przez pracownika dla konkretnego klienta wiek pobierany jest automatycznie
        if (wiek < 18) {
            errorText = "Za młody wiek na wzięcie kredytu";
            isErr = true;
            return false;
        }
        if (wiek > 100) {
            errorText = "Podaj prawidłowy wiek";
            isErr = true;
            return false;
        }

        // walidacja wnioskowanej kwoty kredytu wykonywana jest tylko podczas wyliczania zdolności kredytowej przez pracownika dla konkretnego klienta
        if(!publicCalculation) {
            if(wnioskowanaKwota < 500) {
                errorText = "Minimalna możliwa kwota udzielanego kredytu wynosi 500 PLN";
                isErr = true;
                return false;
            }

            if(wnioskowanaKwota > 1000000) {
                errorText = "Maksymalna możliwa kwota udzielanego kredytu wynosi 1000000 PLN";
                isErr = true;
                return false;
            }
        }

        if (okresSplaty < 1) {
            errorText = "Minimalny okres spłaty kredytu wynosi jeden rok. Podaj inną wartość";
            isErr = true;
            return false;
        }
        if (okresSplaty > 30) {
            errorText = "Maksymalny okres spłaty kredytu wynosi 30 lat. Podaj inną wartość";
            isErr = true;
            return false;
        }

        if (wkladWlasny < 0) {
            errorText = "Podaj prawidłową kwotę wkładu własnego";
            isErr = true;
            return false;
        }
        if (wkladWlasny > 0 && wkladWlasny < 1000) {
            errorText = "Dla kredytu hipotecznego minimalny możliwy wkład własny wynosi 1000 PLN";
            isErr = true;
            return false;
        }

        if (oprocentowanie < 0.5) {
            errorText = "Minimalne możliwe oprocentowanie wynosi 0.5%. Podaj inną wartość";
            isErr = true;
            return false;
        }
        if (oprocentowanie > 15) {
            errorText = "Maksymalne możliwe oprocentowanie wynosi 15%. Podaj inną wartość";
            isErr = true;
            return false;
        }

        if (ratyInne < 0) {
            errorText = "Podaj prawidłową miesięczną kwotę rat aktualnie spłacanych kredytów";
            isErr = true;
            return false;
        }

        if (staleZobowiazania < 0) {
            errorText = "Podaj prawidłową kwotę miesięcznych stałych zobowiązań finansowych";
            isErr = true;
            return false;
        }

        if (miesiecznyDochod < 1500) {
            errorText = "Minimalny miesięczny dochód przy którym można starać się o kredyt wynosi 1500 PLN";
            isErr = true;
            return false;
        }
        if (miesiecznyDochod > 500000) {
            errorText = "Obsługujemy wyłącznie klientów indywidualnych, których miesięczny dochód nie przekracza 500000 PLN";
            isErr = true;
            return false;
        }

        double laczneZobowiazania = ratyInne + staleZobowiazania;
        if (laczneZobowiazania >= miesiecznyDochod * 0.95) {
            errorText = "Dla osoby o podanych danych zdolność kredytowa nie istnieje";
            isErr = true;
            return false;
        }

        int miesiaceSplaty = okresSplaty * 12;
        double miesiecznyRealnyDochod = miesiecznyDochod - laczneZobowiazania;

        final double maksymalnaZajetaPensja;
        if (wiek <= 25) {
            maksymalnaZajetaPensja = 0.20;
        } else if (wiek <= 55) {
            maksymalnaZajetaPensja = 0.45;
        } else {
            maksymalnaZajetaPensja = 0.35;
        }

        double maksymalnaMiesiecznaRata = miesiecznyRealnyDochod * maksymalnaZajetaPensja;
        maksymalnaKwotaKredytu = (maksymalnaMiesiecznaRata - maksymalnaMiesiecznaRata * (oprocentowanie * 0.01)) * miesiaceSplaty;

        // wyliczenia ryzyka udzielenia kredytu oraz obliczanie miesięcznej wysokości rat wykonywane jest tylko podczas wyliczania zdolności kredytowej przez pracownika dla konkretnego klienta
        if(!publicCalculation) {
            if(wnioskowanaKwota > maksymalnaKwotaKredytu) {
                percentageRisk = 100;
            } else {
                percentageRisk = (wnioskowanaKwota/maksymalnaKwotaKredytu) * 100;
            }

            if(percentageRisk > 75) {
                errorText = "Obliczone ryzyko udzielenia kredytu wynosi " + outputFormat.format(percentageRisk) + "%. Maksymalne dopuszczalne ryzyko wynosi 75%";
                isErr = true;
                return false;
            }

            // obliczanie rat
            iloscRat = okresSplaty * 12;
            // przy wysokości raty uwzględniane jest oprocentowanie, mnożenie razy 0.01 przekształca oprocentowanie zapisane na postać użyteczną w obliczeniach (np. 6.5% w oblliczeniach wynosi 0,065)
            wysokoscRaty = (wnioskowanaKwota + wnioskowanaKwota * 0.01 * oprocentowanie) / iloscRat;

            if(wysokoscRaty < 50) {
                errorText = "Wyliczona miesięczna kwota raty kredytu wynosi " + outputFormat.format(wysokoscRaty) + ". Minimalna miesięczna kwota raty kredytu wynosi 50 PLN. Dla podanych parametrów nie można udzielić kredytu";
                isErr = true;
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        String returnedText;

        if (wkladWlasny == 0) {
            returnedText = "Dla podanych danych zdolność kredytowa dla kredytu gotówkowego wynosi: " + outputFormat.format(maksymalnaKwotaKredytu) + " PLN";
        } else {
            double maksymalnaMozliwaKwota = wkladWlasny * 10;

            if (maksymalnaMozliwaKwota < maksymalnaKwotaKredytu) {
                returnedText = "Dla kredytów hipotecznych wymagany jest wkład własny w wysokości co najmniej 10% kwoty kredytu. Z tego powodu zdolność kredytowa dla podanych danych wynosi: " +
                        maksymalnaMozliwaKwota + " PLN. W razie zwiększania wkładu własnego zdolność kredytowa dla kredytu hipotecznego może wzrosnąć do: " + outputFormat.format(maksymalnaKwotaKredytu) + " PLN";
            } else {
                returnedText = "Dla podanych danych zdolność kredytowa dla kredytu hipotecznego wynosi: " + outputFormat.format(maksymalnaKwotaKredytu) + " PLN";
            }
        }

        return returnedText;
    }
}