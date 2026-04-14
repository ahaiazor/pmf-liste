package paralelogram;

public class ListaParalelograma {

    Cvor glava;

    public void dodaj(Paralelogram p) {
        Cvor novi = new Cvor(p);

        // Slučaj 1: lista je prazna, ili novi paralelogram je manji od glave
        // -> novi čvor postaje nova glava
        if (glava == null || novi.info.compareTo(glava.info) <= 0) {
            novi.sledeci = glava;
            glava = novi;
            return;
        }

        // Slučaj 2: tražimo poziciju za dodavanje — idemo kroz listu
        // dok sljedeći čvor postoji i dok je sljedeći čvor manji ili jednak novom
        Cvor trenutni = glava;
        while (trenutni.sledeci != null && trenutni.sledeci.info.compareTo(novi.info) <= 0) {
            trenutni = trenutni.sledeci;
        }

        // Dodajemo novi čvor između trenutni i trenutni.sledeci
        novi.sledeci = trenutni.sledeci;
        trenutni.sledeci = novi;
    }


    public void obrisi(double a, double b) {
        // Uklanjamo čvorove s glave dok god zadovoljavaju uslov a < površina < b
        while (glava != null && glava.info.povrsina() > a && glava.info.povrsina() < b) {
            glava = glava.sledeci;
        }

        // Prolazimo kroz ostatak liste i preskačemo čvorove koji zadovoljavaju uslov
        Cvor trenutni = glava;
        while (trenutni != null && trenutni.sledeci != null) {
            if (trenutni.sledeci.info.povrsina() > a && trenutni.sledeci.info.povrsina() < b) {
                // preskačemo sljedeći čvor (brišemo ga iz liste)
                trenutni.sledeci = trenutni.sledeci.sledeci;
            } else {
                trenutni = trenutni.sledeci;
            }
        }
    }

    public void stampaj() {
        if (glava == null) {
            System.out.println("Lista paralelograma je prazna.");
            return;
        }

        Cvor trenutni = glava;
        while (trenutni != null) {
            System.out.println(trenutni.info);
            trenutni = trenutni.sledeci;
        }
    }



}
