package formula1;

public class ListaVozaca {

    Cvor pocetak;
    Cvor kraj;
    int brojElemenata = 0;

    public void dodaj(Vozac v) {
        Cvor novi = new Cvor(v);
        brojElemenata++; // novi cvor cemo dodati svakako pa broj elemenata mozemo odmah uveccati

        // Slučaj 1: lista je prazna
        // ako je lista prazna, onda je novi cvor i pocetak i kraj
        if (pocetak == null) {
            System.out.println("Lista je prazna. Dodajemo prvi element");
            pocetak = novi;
            kraj = novi;
            return;
        }

        // Slučaj 2: novi vozač je manji ili jednak prvom — postaje novi početak
        // ne moramo brinuti o kraju
        if (novi.info.compareTo(pocetak.info) <= 0) {
            novi.sledeci = pocetak;
            pocetak = novi;
            return;
        }

        // Slučaj 3: tražimo poziciju — idemo dok sljedeći postoji i dok je manji ili jednak novom
        Cvor trenutni = pocetak;
        while (trenutni.sledeci != null && trenutni.sledeci.info.compareTo(novi.info) <= 0) {
            trenutni = trenutni.sledeci;
        }

        // Umetamo novi čvor između trenutni i trenutni.sledeci
        novi.sledeci = trenutni.sledeci;
        trenutni.sledeci = novi;

        // Ako je novi čvor umetnut na kraj, ažuriramo pokazivač kraj
        if (novi.sledeci == null) {
            kraj = novi;
        }
    }

    public void brisi(String ime) {
        // Slučaj 1: lista je prazna — nema šta brisati
        if (pocetak == null) {
            return;
        }

        // Slučaj 2: vozač se nalazi na početku liste
        if (pocetak.info.ime.equals(ime)) {
            pocetak = pocetak.sledeci;
            // ako je lista ostala prazna, ažuriramo i kraj
            if (pocetak == null) {
                kraj = null;
            }
            brojElemenata--;
            return;
        }

        // Slučaj 3: tražimo čvor čiji sledeci sadrži traženo ime
        Cvor trenutni = pocetak;
        while (trenutni.sledeci != null) {
            if (trenutni.sledeci.info.ime.equals(ime)) {

                // ako brišemo zadnji čvor, ažuriramo kraj
                if (trenutni.sledeci == kraj) {
                    kraj = trenutni;
                }
                // preskacemo/brisemo cvor izmedju
                trenutni.sledeci = trenutni.sledeci.sledeci;
                brojElemenata--;
                return;
            }
            trenutni = trenutni.sledeci;
        }
    }

    public void stampaj() {
        Cvor trenutni = pocetak;
        while (trenutni != null) {
            System.out.println(trenutni.info.ime + " - bodovi: " + trenutni.info.ukupnoBodova());
            trenutni = trenutni.sledeci;
        }
    }
}
