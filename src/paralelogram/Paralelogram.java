package paralelogram;

public class Paralelogram implements Comparable<Paralelogram> {

    double[] x;
    double[] y;

    public Paralelogram(double[] x, double[] y) {
        this.x = x;
        this.y = y;
    }

    public double povrsina() {
        // Koristimo Gaussovu (Shoelace) formulu:
        // za svaku stranicu množi se x[i]*y[j] - x[j]*y[i],
        // gdje j označava sljedeće tjeme (pa se zadnje tjeme veže na prvo pomoću % 4)
        double suma = 0;
        for (int i = 0; i < 4; i++) {
            int j = (i + 1) % 4;  // indeks sljedećeg tjemena (4 % 4 = 0, tj. zadnje -> prvo)
            suma += x[i] * y[j] - x[j] * y[i];
        }
        // Formula daje dvostruku površinu s predznakom, pa uzimamo apsolutnu vrijednost i dijelimo s 2
        return Math.abs(suma) / 2.0;
    }

    public double obim() {
        double suma = 0;
        for (int i = 0; i < 4; i++) {
            int j = (i + 1) % 4;  // indeks sljedećeg tjemena (4 % 4 = 0, tj. zadnje -> prvo)
            // razlika koordinata između tjemena i i tjemena j
            double dx = x[j] - x[i];
            double dy = y[j] - y[i];
            // dužina stranice = Euklidska udaljenost između dva tjemena
            suma += Math.sqrt(dx * dx + dy * dy);
        }
        return suma;
    }

    @Override
    public int compareTo(Paralelogram drugi) {
        int cmp = Double.compare(this.povrsina(), drugi.povrsina());
        if (cmp != 0) {
            return cmp;
        }
        return Double.compare(this.obim(), drugi.obim());
    }

    @Override
    public String toString() {
        return "(" + x[0] + "," + y[0] + ")-"
             + "(" + x[1] + "," + y[1] + ")-"
             + "(" + x[2] + "," + y[2] + ")-"
             + "(" + x[3] + "," + y[3] + ")";
    }
}
