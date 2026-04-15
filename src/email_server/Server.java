package email_server;

import java.util.ArrayList;
import java.util.List;

public class Server {
    List<Korisnik> korisnici;

    void prikaziKorisnike() {
        for (int i = 0; i < korisnici.size(); i++) {
            Korisnik k = korisnici.get(i);
            System.out.println("Ime: " + k.imeKorisnika + ", Email: " + k.emailAdresa);
        }
    }


    void sortirajKorisnike() {
        // Koristimo "bubble sort": poredimo svaka dva susjedna korisnika i
        // mijenjamo ih mjestima ako nisu u pravom redoslijedu.
        // Ponavljamo to dok cijela lista ne bude sortirana.
        for (int i = 0; i < korisnici.size() - 1; i++) {
            for (int j = 0; j < korisnici.size() - 1 - i; j++) {
                // compareTo vraca negativan broj ako je prvi string manji (dolazi prije u abecedi),
                // 0 ako su jednaki, ili pozitivan broj ako je prvi veci.
                if (korisnici.get(j).emailAdresa.compareTo(korisnici.get(j + 1).emailAdresa) > 0) {
                    Korisnik privremeni = korisnici.get(j);
                    korisnici.set(j, korisnici.get(j + 1));
                    korisnici.set(j + 1, privremeni);
                }
            }
        }
    }


    void otvoriNalog(String imeKorisnika, String emailAdresa) {
        // Prolazimo kroz postojece korisnike i provjeravamo da li neko vec ima tu email adresu
        for (int i = 0; i < korisnici.size(); i++) {
            Korisnik k = korisnici.get(i);
            if (k.emailAdresa.equals(emailAdresa)) {
                System.out.println("Greska: email adresa " + emailAdresa + " je vec zauzeta.");
                return; // Izlazimo iz metode, nalog se nece kreirati
            }
        }

        // Ako smo prosli provjeru, kreiramo novi objekat tipa Korisnik
        Korisnik novi = new Korisnik(imeKorisnika, emailAdresa, new ArrayList<>(), new ArrayList<>());

        // Dodajemo novog korisnika u listu na serveru
        korisnici.add(novi);
        System.out.println("Nalog uspjesno otvoren za: " + imeKorisnika);
    }

    // f) Brise korisnika sa datom email adresom iz liste
    void obrisiNalog(String emailAdresa) {
        // Trazimo korisnika u listi po email adresi
        for (int i = 0; i < korisnici.size(); i++) {
            Korisnik k = korisnici.get(i);
            if (k.emailAdresa.equals(emailAdresa)) {
                korisnici.remove(k);
                System.out.println("Nalog " + emailAdresa + " je uspjesno obrisan.");
                return; // Nasli smo i obrisali korisnika, nema potrebe dalje pretragivati
            }
        }

        // Ako smo prosli cijelu listu a nismo nasli korisnika, stampa se greska
        System.out.println("Greska: korisnik sa email adresom " + emailAdresa + " ne postoji.");
    }

    // g) Salje poruku od posiljaoca primaocu:
    //    - dodaje poruku u poslate poruke posiljaoca
    //    - dodaje poruku u prijemno sanduce primaoca
    void posaljiPoruku(Korisnik posiljalac, Korisnik primalac, String tekst) {
        // Pravimo string koji opisuje poruku (ko je salje, kome, i sadrzaj)
        String poruka = "Od: " + posiljalac.emailAdresa +
                        " | Za: " + primalac.emailAdresa +
                        " | Poruka: " + tekst;

        // Dodajemo poruku u listu poslatih poruka korisnika koji salje
        posiljalac.poslatePoruke.add(poruka);

        // Dodajemo istu poruku u prijemno sanduce korisnika koji prima
        primalac.prijemnoSanduce.add(poruka);

        System.out.println("Poruka uspjesno poslana.");
    }
}

