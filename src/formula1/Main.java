package formula1;

public class Main {

    public static void main(String[] args) {

        // Vozac(ime, tim, pobjede[], trening[])
        // pobjede[] - bodovi po trkama, trening[] - pozicije na treninzima

        Vozac hamilton = new Vozac("Hamilton", "Mercedes",
                new int[]{25, 18, 25, 15},   // ukupno: 83
                new int[]{1, 2, 1, 3});       // 2 prva mjesta

        Vozac verstappen = new Vozac("Verstappen", "Red Bull",
                new int[]{18, 25, 25, 15},   // ukupno: 83 (isti bodovi kao Hamilton)
                new int[]{1, 1, 2, 2});      // 2 prva mjesta (isti — ide abecedni poredak)

        Vozac leclerc = new Vozac("Leclerc", "Ferrari",
                new int[]{10, 12, 18, 25},   // ukupno: 65
                new int[]{2, 1, 1, 1});      // 3 prva mjesta

        Vozac norris = new Vozac("Norris", "McLaren",
                new int[]{12, 10, 10, 18},   // ukupno: 50
                new int[]{3, 3, 2, 2});      // 0 prvih mjesta

        Vozac russell = new Vozac("Russell", "Mercedes",
                new int[]{83, 0, 0, 0},      // ukupno: 83 (isti kao Hamilton i Verstappen)
                new int[]{1, 1, 1, 2});      // 3 prva mjesta (najviše od trojice sa 83 boda)

        // --- Test compareTo ---
        System.out.println("=== compareTo ===");
        // Hamilton vs Verstappen: isti bodovi (83), ista prva mjesta (2) -> abecedni: H < V -> Hamilton manji
        System.out.println("Hamilton.compareTo(Verstappen) < 0 (abecedno): " + (hamilton.compareTo(verstappen) < 0));
        // Russell vs Hamilton: isti bodovi (83), Russell ima 3 prva mjesta, Hamilton 2 -> Russell veći
        System.out.println("Russell.compareTo(Hamilton) > 0 (više prvih mjesta): " + (russell.compareTo(hamilton) > 0));
        // Hamilton vs Leclerc: Hamilton više bodova -> Hamilton veći
        System.out.println("Hamilton.compareTo(Leclerc) > 0 (više bodova): " + (hamilton.compareTo(leclerc) > 0));

        // --- Test dodaj (rastući poredak) ---
        ListaVozaca lista = new ListaVozaca();
        System.out.println("\n=== Dodavanje vozača ===");
        lista.dodaj(hamilton);
        lista.dodaj(verstappen);
        lista.dodaj(leclerc);
        lista.dodaj(norris);
        lista.dodaj(russell);

        System.out.println("Lista nakon dodavanja (rastuće po bodovima):");
        lista.stampaj();

        // --- Test brisi ---
        System.out.println("\n=== brisi(\"Leclerc\") ===");
        lista.brisi("Leclerc");
        lista.stampaj();
        System.out.println("Broj elemenata: " + lista.brojElemenata);

        System.out.println("\n=== brisi(\"Norris\") — brisanje s pocetka ===");
        lista.brisi("Norris");
        lista.stampaj();
        System.out.println("Broj elemenata: " + lista.brojElemenata);

        System.out.println("\n=== brisi(\"Russell\") — brisanje s kraja ===");
        lista.brisi("Russell");
        lista.stampaj();
        System.out.println("Broj elemenata: " + lista.brojElemenata);

        System.out.println("\n=== brisi(\"Alonso\") — vozač nije u listi ===");
        lista.brisi("Alonso");
        lista.stampaj();
        System.out.println("Broj elemenata: " + lista.brojElemenata);
    }
}
