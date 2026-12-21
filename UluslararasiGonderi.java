public class UluslararasiGonderi extends Gonderi {
    private String ulke;
    private double gumrukBedeli;

    public UluslararasiGonderi(String takipNo, String gonderen, String alici,
                               double agirlikKg, String ulke, double gumrukBedeli) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (ulke == null || ulke.isBlank()) {
            throw new IllegalArgumentException("Ülke adı boş olamaz.");
        }
        if (gumrukBedeli < 0) {
            throw new IllegalArgumentException("Gümrük bedeli negatif olamaz: " + gumrukBedeli);
        }
        this.ulke = ulke;
        this.gumrukBedeli = gumrukBedeli;
    }

    public String getUlke() {
        return ulke;
    }

    public double getGumrukBedeli() {
        return gumrukBedeli;
    }

    @Override
    public double ucretHesapla() {
        return 150.0 + agirlikUcreti(25.0) + gumrukBedeli;
    }

    @Override
    public int teslimGunu() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tür: Uluslararası | Ülke: " + ulke
                + " | Gümrük: " + gumrukBedeli + " TL";
    }
}
