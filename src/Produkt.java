// Produkt-klass för streams-uppgiften
public class Produkt {
    private String namn;
    private String kategori;
    private double pris;
    private int antal;

    public Produkt(String namn, String kategori, double pris, int antal) {
        this.namn = namn;
        this.kategori = kategori;
        this.pris = pris;
        this.antal = antal;
    }

    public String getNamn() { return namn; }
    public String getKategori() { return kategori; }
    public double getPris() { return pris; }
    public int getAntal() { return antal; }

    @Override
    public String toString() {
        return namn + " [" + kategori + "] - " + pris + " kr, " + antal + " st";
    }
}
