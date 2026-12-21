public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici,
                          double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {
        double ekUcret = ayniGun ? 50.0 : 0.0;
        return 70.0 + agirlikUcreti(12.0) + ekUcret;
    }

    @Override
    public int teslimGunu() {
        return ayniGun ? 0 : 1;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tür: Ekspres | Aynı Gün: " + (ayniGun ? "Evet" : "Hayır");
    }
}
