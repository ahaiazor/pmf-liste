package zad5;

public class Datum implements Comparable<Datum>{

    private int dan;
    private int mesec;
    private int godina;

    public Datum(int dan, int mesec, int godina) {
        if (!jeValidanDatum(dan, mesec, godina)) {
            throw new IllegalArgumentException("Neispravan datum: " + dan + "." + mesec + "." + godina);
        }
        this.dan = dan;
        this.mesec = mesec;
        this.godina = godina;
    }


    private static boolean jeValidanDatum(int dan, int mesec, int godina) {
        if (godina < 1) {
            return false;
        }
        if (mesec < 1 || mesec > 12) {
            return false;
        }
        if (dan < 1) {
            return false;
        }

        // Broj dana u svakom mjesecu (februar privremeno 28, koriguje se za prestupne)
        int[] daniUMjesecu = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (jePrestupna(godina)) {
            daniUMjesecu[1] = 29;  // februar u prestupnoj godini ima 29 dana
        }

        return dan <= daniUMjesecu[mesec - 1];
    }

    private static boolean jePrestupna(int godina) {
        // Djeljiva sa 400 -> prestupna
        // Djeljiva sa 100 (a nije sa 400) -> nije prestupna
        // Djeljiva sa 4 (a nije sa 100) -> prestupna
        return (godina % 400 == 0) || (godina % 100 != 0 && godina % 4 == 0);
    }

    @Override
    public int compareTo(Datum drugi) {
        if (this.godina != drugi.godina) {
            return Integer.compare(this.godina, drugi.godina);
        }
        if (this.mesec != drugi.mesec) {
            return Integer.compare(this.mesec, drugi.mesec);
        }
        return Integer.compare(this.dan, drugi.dan);
    }

    public String toString() {
        return dan + "." + mesec + "." + godina;
    }


}
