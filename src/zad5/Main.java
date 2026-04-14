package zad5;

public class Main {

    public static void main(String[] args) {

        // --- Testiranje klase Datum ---
        System.out.println("=== Datum: prestupne godine ===");
        System.out.println("2000 (prestupna) -> 29.2.2000: " + new Datum(29, 2, 2000));
        System.out.println("1996 (prestupna) -> 29.2.1996: " + new Datum(29, 2, 1996));
        System.out.println("1892 (prestupna) -> 29.2.1892: " + new Datum(29, 2, 1892));

        try {
            new Datum(29, 2, 1900);  // 1900 nije prestupna
            System.out.println("GRESKA: 29.2.1900 prihvacen!");
        } catch (IllegalArgumentException e) {
            System.out.println("Ispravno odbijen 29.2.1900: " + e.getMessage());
        }

        try {
            new Datum(29, 2, 2007);  // 2007 nije prestupna
            System.out.println("GRESKA: 29.2.2007 prihvacen!");
        } catch (IllegalArgumentException e) {
            System.out.println("Ispravno odbijen 29.2.2007: " + e.getMessage());
        }

        try {
            new Datum(31, 4, 2024);  // april ima 30 dana
            System.out.println("GRESKA: 31.4.2024 prihvacen!");
        } catch (IllegalArgumentException e) {
            System.out.println("Ispravno odbijen 31.4.2024: " + e.getMessage());
        }

        // --- Kreiranje radnika ---
        // Ana: zaposlena 1.1.2010 - 31.12.2015, i 1.3.2018 - još uvijek zaposlena (null)
        Radnik ana = new Radnik("1234", "Ana Anić", 10, 2500,
                new Posao[]{
                        new Posao("Firma A", new Datum(1, 1, 2010), new Datum(31, 12, 2015)),
                        new Posao("Firma B", new Datum(1, 3, 2018), null)
                });

        // Pero: zaposlen 1.6.2012 - 30.6.2020
        Radnik pero = new Radnik("5678", "Pero Perić", 8, 2000,
                new Posao[]{
                        new Posao("Firma C", new Datum(1, 6, 2012), new Datum(30, 6, 2020))
                });

        // Maja: zaposlena 1.1.2020 - još uvijek zaposlena (null)
        Radnik maja = new Radnik("9012", "Maja Majić", 4, 1800,
                new Posao[]{
                        new Posao("Firma D", new Datum(1, 1, 2020), null)
                });

        // Ivan: zaposlen 5.5.2005 - 1.1.2009
        Radnik ivan = new Radnik("3456", "Ivan Ivanić", 15, 3000,
                new Posao[]{
                        new Posao("Firma E", new Datum(5, 5, 2005), new Datum(1, 1, 2009))
                });

        // --- Test dodaj i stampaj ---
        DblLista lista = new DblLista();
        System.out.println("\n=== Dodavanje radnika (dodaj na pocetak) ===");
        lista.dodaj(ivan);   // glava: Ivan
        lista.dodaj(pero);   // glava: Pero
        lista.dodaj(ana);    // glava: Ana
        lista.dodaj(maja);   // glava: Maja
        System.out.println("Lista nakon dodavanja (obrnuti redosljed):");
        lista.stampaj();

        // --- Test stampajZaposleneNaDatum ---
        Datum d1 = new Datum(1, 7, 2012);  // Ana(Firma A) DA, Pero DA, Maja NE, Ivan NE
        System.out.println("\n=== Zaposleni na datum " + d1 + " ===");
        lista.stampajZaposleneNaDatum(d1);

        Datum d2 = new Datum(1, 6, 2019);  // Ana(Firma B) NE, Pero DA, Maja NE, Ivan NE
        System.out.println("\n=== Zaposleni na datum " + d2 + " ===");
        lista.stampajZaposleneNaDatum(d2);

        Datum d3 = new Datum(1, 1, 2023);  // Ana(Firma B) DA (null), Pero NE, Maja DA (null), Ivan NE
        System.out.println("\n=== Zaposleni na datum " + d3 + " (jos zaposleni -> null) ===");
        lista.stampajZaposleneNaDatum(d3);

        // --- Test ukloni ---
        System.out.println("\n=== ukloni(\"1234\") — Ana (glava) ===");
        lista.ukloni("1234");
        lista.stampaj();

        System.out.println("\n=== ukloni(\"3456\") — Ivan (kraj) ===");
        lista.ukloni("3456");
        lista.stampaj();

        System.out.println("\n=== ukloni(\"0000\") — nepostojeci maticni broj ===");
        lista.ukloni("0000");
        lista.stampaj();
    }
}
