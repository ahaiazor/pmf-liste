package formula1;

public class Vozac implements Comparable<Vozac>{

    String ime;
    String tim;
    int[] pobjede;
    int[] trening;

    public Vozac(String ime, String tim, int[] pobjede, int[] trening) {
        this.ime = ime;
        this.tim = tim;
        this.pobjede = pobjede;
        this.trening = trening;
    }

    public int ukupnoBodova() {
        int suma = 0;
        for (int i=0; i<pobjede.length; i++) {
            suma += pobjede[i];
        }
        return suma;
    }

    public int brojPrvihMjestaTrening() {
        int broj = 0;
        for (int i=0; i<trening.length; i++) {
            if (trening[i] == 1) {
                broj++;
            }
        }
        return broj;
    }

    @Override
    public int compareTo(Vozac drugi) {
        // Veći je vozač s više bodova na trkama
        int cmp = Integer.compare(this.ukupnoBodova(), drugi.ukupnoBodova());
        if (cmp != 0) {
            return cmp;
        }

        // Ako su bodovi jednaki, veći je onaj s više prvih mjesta na treninzima
        cmp = Integer.compare(this.brojPrvihMjestaTrening(), drugi.brojPrvihMjestaTrening());
        if (cmp != 0) {
            return cmp;
        }

        // Ako je i to jednako, poredak je abecedni (manji je onaj koji je ranije po abecedi)
        return this.ime.compareTo(drugi.ime);
    }
}
