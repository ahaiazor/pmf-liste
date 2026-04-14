package zad5;

public class Posao {
    private String nazivPoslodavca;
    private Datum datumZaposlenja;
    private Datum datumPrestankaZaposlenja;

    public Posao(String nazivPoslodavca, Datum datumZaposlenja, Datum datumPrestankaZaposlenja) {
        this.nazivPoslodavca = nazivPoslodavca;
        this.datumZaposlenja = datumZaposlenja;
        this.datumPrestankaZaposlenja = datumPrestankaZaposlenja;
    }

    public Datum getDatumZaposlenja() { return datumZaposlenja; }
    public Datum getDatumPrestankaZaposlenja() { return datumPrestankaZaposlenja; }
}
