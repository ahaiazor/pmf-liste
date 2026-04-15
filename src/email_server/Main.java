package email_server;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // --- Priprema: kreiramo server sa praznom listom korisnika ---
        Server server = new Server();
        server.korisnici = new ArrayList<>();

        System.out.println("=== Test: otvoriNalog ===");
        server.otvoriNalog("Ana Anic", "ana@email.com");
        server.otvoriNalog("Boran Boric", "boran@email.com");
        server.otvoriNalog("Cedo Cedic", "cedo@email.com");
        // Pokusaj otvaranja naloga sa vec zauzetom email adresom (ocekujemo grešku)
        server.otvoriNalog("Duplikat", "ana@email.com");

        System.out.println("\n=== Test: prikaziKorisnike ===");
        server.prikaziKorisnike();

        System.out.println("\n=== Test: sortirajKorisnike ===");
        // Dodajemo korisnika ciji email dolazi prije ostalih abecedno
        server.otvoriNalog("Zana Zanic", "aaa@email.com");
        System.out.println("Prije sortiranja:");
        server.prikaziKorisnike();
        server.sortirajKorisnike();
        System.out.println("Nakon sortiranja:");
        server.prikaziKorisnike();

        System.out.println("\n=== Test: posaljiPoruku ===");
        // Dohvatamo korisnike iz liste po indeksu (nakon sortiranja)
        Korisnik ana   = server.korisnici.get(1); // ana@email.com
        Korisnik boran = server.korisnici.get(2); // boran@email.com
        server.posaljiPoruku(ana, boran, "Zdravo Borane!");
        server.posaljiPoruku(boran, ana, "Ćao Ana, kako si?");
        server.posaljiPoruku(ana, boran, "Super, hvala!");

        System.out.println("\n=== Test: prikaziPrimljene i prikaziPoslate ===");
        System.out.println("Anine primljene poruke (1 do 5 - kraj je veci od broja poruka):");
        ana.prikaziPrimljene(1, 5);
        System.out.println("Anine poslate poruke (1 do 2):");
        ana.prikaziPoslate(1, 2);
        System.out.println("Boranove primljene poruke (1 do 2):");
        boran.prikaziPrimljene(1, 2);
        System.out.println("Nevalidan opseg (pocetak=0):");
        ana.prikaziPrimljene(0, 2);

        System.out.println("\n=== Test: obrisiNalog ===");
        server.obrisiNalog("cedo@email.com");
        // Pokusaj brisanja nepostojece email adrese (ocekujemo grešku)
        server.obrisiNalog("nepostoji@email.com");
        System.out.println("Korisnici nakon brisanja:");
        server.prikaziKorisnike();
    }
}
