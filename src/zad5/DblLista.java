package zad5;

public class DblLista {

    Cvor glava;

    // Dodaje radnika na početak liste
    public void dodaj(Radnik r) {
        Cvor novi = new Cvor(r);
        novi.sledeci = glava;
        glava = novi;
    }

    // Štampa sve radnike u listi
    public void stampaj() {
        if (glava == null) {
            System.out.println("Lista je prazna.");
            return;
        }
        Cvor trenutni = glava;
        while (trenutni != null) {
            System.out.println(trenutni.info);
            trenutni = trenutni.sledeci;
        }
    }

    // Uklanja radnika sa datim matičnim brojem
    public void ukloni(String maticniBroj) {
        // Slučaj 1: lista je prazna
        if (glava == null) {
            return;
        }

        // Slučaj 2: radnik se nalazi na početku liste
        if (glava.info.getMaticniBroj().equals(maticniBroj)) {
            glava = glava.sledeci;
            return;
        }

        // Slučaj 3: tražimo čvor čiji sledeci sadrži traženi matični broj
        Cvor trenutni = glava;
        while (trenutni.sledeci != null) {
            if (trenutni.sledeci.info.getMaticniBroj().equals(maticniBroj)) {
                trenutni.sledeci = trenutni.sledeci.sledeci;
                return;
            }
            trenutni = trenutni.sledeci;
        }
    }

    // Štampa imena i matične brojeve radnika koji su datuma d bili u radnom odnosu.
    // Radnik je bio u radnom odnosu na datum d ako postoji zaposlenje gdje:
    //   datumZaposlenja <= d  AND  (datumPrestankaZaposlenja >= d  ILI  još uvijek zaposlen -> null)
    public void stampajZaposleneNaDatum(Datum d) {
        Cvor trenutni = glava;
        while (trenutni != null) {
            Radnik r = trenutni.info;
            for (int i = 0; i < r.getZaposlenja().length; i++) {
                Posao p = r.getZaposlenja()[i];
                boolean zaposlenOd = p.getDatumZaposlenja().compareTo(d) <= 0;
                boolean josZaposlen = p.getDatumPrestankaZaposlenja() == null;
                boolean zaposlenDo = josZaposlen || p.getDatumPrestankaZaposlenja().compareTo(d) >= 0;
                if (zaposlenOd && zaposlenDo) {
                    System.out.println(r.getIme() + " (MB: " + r.getMaticniBroj() + ")");
                    break;  // ne ispisujemo istog radnika više puta ako ima više zaposlenja
                }
            }
            trenutni = trenutni.sledeci;
        }
    }
}
