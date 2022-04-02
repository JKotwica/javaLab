package com.piotrowski_kotwica.javalab;

public class ZdolnoscCalculator {
    private int wiek;
    private int okresSplaty;
    private double wkladWlasny;
    private double oprocentowanie;
    private double ratyInne;
    private double staleZobowiazania;
    private double miesiecznyDochod;
    private double maksymalnaKwotaKredytu;
    private int wiekZyranta;
    private double ratyInneZyranta;
    private double staleZobowiazaniaZyranta;
    private double miesiecznyDochodZyranta;
    private boolean isZyrant = false;
    private boolean isErr = false;
    private String errorText;

    public ZdolnoscCalculator(){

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
        this.ratyInne = ratyInne;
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

    public int getWiekZyranta() {
        return wiekZyranta;
    }

    public void setWiekZyranta(int wiekZyranta) {
        this.wiekZyranta = wiekZyranta;
    }

    public double getRatyInneZyranta() {
        return ratyInneZyranta;
    }

    public void setRatyInneZyranta(double ratyInneZyranta) {
        this.ratyInneZyranta = ratyInneZyranta;
    }

    public double getStaleZobowiazaniaZyranta() {
        return staleZobowiazaniaZyranta;
    }

    public void setStaleZobowiazaniaZyranta(double staleZobowiazaniaZyranta) {
        this.staleZobowiazaniaZyranta = staleZobowiazaniaZyranta;
    }

    public double getMiesiecznyDochodZyranta() {
        return miesiecznyDochodZyranta;
    }

    public void setMiesiecznyDochodZyranta(double miesiecznyDochodZyranta) {
        this.miesiecznyDochodZyranta = miesiecznyDochodZyranta;
    }

    public boolean isZyrant() {
        return isZyrant;
    }

    public void setZyrant(boolean isZyrant) {
        this.isZyrant = isZyrant;
    }

    public boolean isErr() {
        return isErr;
    }

    public String getErrorText() {
        return errorText;
    }

    @Override
    public String toString() {
        return "w wieku " + wiek +
                " lat/a, posiadającej stałe zobowiązania w wysokości " + staleZobowiazania +
                "zł, miesięczny dochód w wysokości " + miesiecznyDochod +
                "zł, oraz raty innych kredytów w wysokości " + ratyInne +
                "zł";
    }

    public String printZdolnosc() {
        String returnedText;

        if (wkladWlasny == 0) {
            returnedText = "Dla osoby " + toString() + " zdolność kredytowa dla kredytu gotówkowego wynosi: " + maksymalnaKwotaKredytu + "zł";
        } else {
            double maksymalnaMozliwaKwota = wkladWlasny * 10;

            if (maksymalnaMozliwaKwota < maksymalnaKwotaKredytu) {
                returnedText = "Dla kredytów hipotecznych wymagany jest wkład własny w wysokości co najmniej 10% kwoty kredytu. Z tego powodu zdolność kredytowa dla osoby " + toString() + " wynosi: " +
                        maksymalnaMozliwaKwota + "zł. Jeśli zwiększysz wkład własny to zdolność kredytowa dla kredytu hipotecznego może wzrosnąć do: " + maksymalnaKwotaKredytu + "zł.";
            } else {
                returnedText = "Dla osoby " + toString() + " zdolność kredytowa dla kredytu hipotecznego wynosi: " + maksymalnaKwotaKredytu + "zł";
            }
        }

        return returnedText;
    }

    public void calculate() {
        isErr = false;

        if (wiek < 18) {
            errorText = "Za młody wiek na wzięcie kredytu.";
            isErr = true;
        }
        if (wiek > 100) {
            errorText = "Podaj prawidłowy wiek";
            isErr = true;
        }

        if (okresSplaty < 1) {
            errorText = "Minimalny okres spłaty kredytu wynosi jeden rok. Podaj inną wartość.";
            isErr = true;
        }
        if (okresSplaty > 30) {
            errorText = "Maksymalny okres spłaty kredytu wynosi 30 lat. Podaj inną wartość.";
            isErr = true;
        }

        if (wkladWlasny < 0) {
            errorText = "Podaj prawidłową liczbę.";
            isErr = true;
        }
        if (wkladWlasny > 0 && wkladWlasny < 1000) {
            errorText = "Dla kredytu hipotecznego minimalny możliwy wkład własny wynosi 1000 zł. Podaj inną wartość jeśli chcesz obliczyć zdolność.";
            isErr = true;
        }

        if (oprocentowanie < 0.5) {
            errorText = "Minimalne możliwe oprocentowanie wynosi 0.5%. Podaj inną wartość.";
            isErr = true;
        }
        if (oprocentowanie > 15) {
            errorText = "Maksymalne możliwe oprocentowanie wynosi 15%. Podaj inną wartość.";
            isErr = true;
        }

        if (ratyInne < 0) {
            errorText = "Podaj prawidłową wartość.";
            isErr = true;
        }

        if (staleZobowiazania < 0) {
            errorText = "Podaj prawidłową wartość.";
            isErr = true;
        }

        if (miesiecznyDochod < 0) {
            errorText = "Podaj prawidłową wartość";
            isErr = true;
        }
        if (miesiecznyDochod < 1500) {
            errorText = "Minimalny miesięczny dochód przy którym można starać się o kredyt wynosi 1500zł. Podaj inną wartość jeśli chcesz obliczyć zdolność.";
            isErr = true;
        }

        // ZYRANT start
        if(isZyrant) {
            if (wiekZyranta < 18) {
                errorText = "Za młody wiek na bycie żyrantem kredytu.";
                isErr = true;
            }
            if (wiekZyranta > 100) {
                errorText = "Podaj prawidłowy wiek żyranta";
                isErr = true;
            }

            if (ratyInneZyranta < 0) {
                errorText = "Podaj prawidłową wartość.";
                isErr = true;
            }

            if (staleZobowiazaniaZyranta < 0) {
                errorText = "Podaj prawidłową wartość.";
                isErr = true;
            }

            if (miesiecznyDochodZyranta < 0) {
                errorText = "Podaj prawidłową wartość";
                isErr = true;
            }
            if (miesiecznyDochodZyranta < 1500) {
                errorText = "Minimalny miesięczny dochód przy którym można być żyrantem kredytu wynosi 1500zł. Podaj inną wartość lub nie uwzględniaj żyranta jeśli chcesz obliczyć zdolność.";
                isErr = true;
            }
        }

        double laczneZobowiazaniaZyranta = getRatyInneZyranta() + getStaleZobowiazaniaZyranta();
        double miesiecznyRealnyDochodZyranta = getMiesiecznyDochodZyranta() - laczneZobowiazaniaZyranta;

        double maksymalnaZajetaPensjaZyranta;
        if (getWiekZyranta() <= 25) {
            maksymalnaZajetaPensjaZyranta = 0.35;
        } else if (getWiekZyranta() <= 55) {
            maksymalnaZajetaPensjaZyranta = 0.55;
        } else {
            maksymalnaZajetaPensjaZyranta = 0.65;
        }

        double maksymalnaMiesiecznaRataZyranta = miesiecznyRealnyDochodZyranta * maksymalnaZajetaPensjaZyranta;
        // ZYRANT end

        double laczneZobowiazania = ratyInne + staleZobowiazania;
        if (laczneZobowiazania >= miesiecznyDochod * 0.95) {
            errorText = "Dla osoby o podanych danych zdolność kredytowa nie istnieje";
            isErr = true;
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

        double maksymalnaMiesiecznaRata = miesiecznyRealnyDochod * maksymalnaZajetaPensja + maksymalnaMiesiecznaRataZyranta;
        maksymalnaKwotaKredytu = (maksymalnaMiesiecznaRata - maksymalnaMiesiecznaRata * (oprocentowanie * 0.1)) * miesiaceSplaty;
    }
}