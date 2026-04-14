package paralelogram;

public class Main {

    public static void main(String[] args) {

        // --- Testiranje klase Paralelogram ---

        // Kvadrat 1x1, površina = 1, obim = 4
        Paralelogram p1 = new Paralelogram(
                new double[]{0, 0, 1, 1},
                new double[]{0, 1, 1, 0}
        );

        // Pravougaonik 2x1, površina = 2, obim = 6
        Paralelogram p2 = new Paralelogram(
                new double[]{0, 0, 2, 2},
                new double[]{0, 1, 1, 0}
        );

        // Pravougaonik 3x1, površina = 3, obim = 8
        Paralelogram p3 = new Paralelogram(
                new double[]{0, 0, 3, 3},
                new double[]{0, 1, 1, 0}
        );

        // Pravougaonik 2x2, površina = 4, obim = 8
        Paralelogram p4 = new Paralelogram(
                new double[]{0, 0, 2, 2},
                new double[]{0, 2, 2, 0}
        );

        // Dva paralelograma iste površine (2), ali različitog obima — za test compareTo
        // p2: površina = 2, obim = 6
        // p5: površina = 2, obim veći od 6
        Paralelogram p5 = new Paralelogram(
                new double[]{0, 0.5, 2.5, 2},
                new double[]{0, 2,   2,   0}
        );

        System.out.println("=== toString ===");
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);
        System.out.println("p4: " + p4);
        System.out.println("p5: " + p5);

        System.out.println("\n=== Površina i obim ===");
        System.out.println("p1 -> površina: " + p1.povrsina() + ", obim: " + p1.obim());
        System.out.println("p2 -> površina: " + p2.povrsina() + ", obim: " + p2.obim());
        System.out.println("p3 -> površina: " + p3.povrsina() + ", obim: " + p3.obim());
        System.out.println("p4 -> površina: " + p4.povrsina() + ", obim: " + p4.obim());
        System.out.println("p5 -> površina: " + p5.povrsina() + ", obim: " + p5.obim());

        System.out.println("\n=== compareTo ===");
        System.out.println("p1.compareTo(p2) < 0 (p1 manji): " + (p1.compareTo(p2) < 0));
        System.out.println("p2.compareTo(p1) > 0 (p2 veći):  " + (p2.compareTo(p1) > 0));
        System.out.println("p2.compareTo(p5): iste površine, p2 manji obim -> negativan: " + p2.compareTo(p5));

        // --- Testiranje klase ListaParalelograma ---

        ListaParalelograma lista = new ListaParalelograma();

        System.out.println("\n=== Dodavanje u listu (rastući poredak) ===");
        lista.dodaj(p4);  // površina 4
        lista.dodaj(p1);  // površina 1
        lista.dodaj(p3);  // površina 3
        lista.dodaj(p2);  // površina 2
        lista.dodaj(p5);  // površina 2, veći obim (ide iza p2)
        System.out.println("Lista nakon dodavanja p4, p1, p3, p2, p5:");
        lista.stampaj();

        System.out.println("\n=== obrisi(1, 3): brišemo površine > 1 i < 3 (dakle površina = 2) ===");
        lista.obrisi(1, 3);
        lista.stampaj();

        System.out.println("\n=== obrisi(0, 5): brišemo sve preostale (površine 1, 3, 4) ===");
        lista.obrisi(0, 5);
        lista.stampaj();
    }
}
