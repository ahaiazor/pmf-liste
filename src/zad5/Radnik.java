package zad5;

public class Radnik {

    private String maticniBroj;
    private String ime;
    private int staz;
    private float plata;
    private Posao[] zaposlenja;


    public Radnik(String maticniBroj, String ime, int staz, float plata, Posao[] zaposlenja) {
        this.maticniBroj = maticniBroj;
        this.ime = ime;
        this.staz = staz;
        this.plata = plata;
        this.zaposlenja = zaposlenja;
    }


    public String getMaticniBroj() {
        return maticniBroj;
    }


    public String getIme() {
        return ime;
    }


    public int getStaz() {
        return staz;
    }


    public float getPlata() {
        return plata;
    }


    public Posao[] getZaposlenja() {
        return zaposlenja;
    }


    @Override
    public String toString() {
        return ime + " (MB: " + maticniBroj + ", staz: " + staz + ", plata: " + plata + ")";
    }
}
