package email_server;

import java.util.List;

public class Korisnik {

    String imeKorisnika;
    String emailAdresa;
    List<String> prijemnoSanduce;
    List<String> poslatePoruke;


    public Korisnik(String imeKorisnika, String emailAdresa, List<String> prijemnoSanduce, List<String> poslatePoruke) {
        this.imeKorisnika = imeKorisnika;
        this.emailAdresa = emailAdresa;
        this.prijemnoSanduce = prijemnoSanduce;
        this.poslatePoruke = poslatePoruke;
    }


    void prikaziPrimljene(int pocetak, int kraj) {
        // Provjera: redni brojevi moraju biti pozitivni (1 ili vise)
        // i pocetak ne smije biti veci od kraja
        if (pocetak < 1 || pocetak > kraj) {
            System.out.println("Greska: nevazeci opseg poruka.");
            return;
        }

        // Ako je kraj veci od broja poruka u listi, smanjimo ga na stvarni broj poruka.
        // Na primjer, ako ima 5 poruka a zatrazimo kraj=10, stampacemo samo do 5.
        if (kraj > prijemnoSanduce.size()) {
            kraj = prijemnoSanduce.size();
        }

        // Prolazimo kroz poruke od rednog broja pocetak do kraj (ukljucivo)
        for (int i = pocetak; i <= kraj; i++) {
            // Lista u Javi koristi indekse koji krecu od 0,
            // ali redni brojevi poruka krecu od 1, pa koristimo i-1 kao indeks
            System.out.println(i + ". " + prijemnoSanduce.get(i - 1));
        }
    }

    void prikaziPoslate(int pocetak, int kraj) {
        // Provjera: redni brojevi moraju biti pozitivni (1 ili vise)
        // i pocetak ne smije biti veci od kraja
        if (pocetak < 1 || pocetak > kraj) {
            System.out.println("Greska: nevazeci opseg poruka.");
            return;
        }

        // Ako je kraj veci od broja poruka u listi, smanjimo ga na stvarni broj poruka.
        // Na primjer, ako ima 3 poruke a zatrazimo kraj=7, stampacemo samo do 3.
        if (kraj > poslatePoruke.size()) {
            kraj = poslatePoruke.size();
        }

        // Prolazimo kroz poruke od rednog broja pocetak do kraj (ukljucivo)
        for (int i = pocetak; i <= kraj; i++) {
            // Lista u Javi koristi indekse koji krecu od 0,
            // ali redni brojevi poruka krecu od 1, pa koristimo i-1 kao indeks
            System.out.println(i + ". " + poslatePoruke.get(i - 1));
        }
    }
}
