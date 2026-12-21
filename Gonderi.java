public abstract class Gonderi {
    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;

    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException(
                    "Takip numarası 'KG' ile başlamalı ve 8 karakter olmalıdır: " + takipNo);
        }
        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gönderen adı boş olamaz.");
        }
        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alıcı adı boş olamaz.");
        }
        if (agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException(
                    "Ağırlık 0'dan büyük ve en fazla 50 kg olmalıdır: " + agirlikKg);
        }

        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }

    public String getTakipNo() {
        return takipNo;
    }

    public String getGonderen() {
        return gonderen;
    }

    public String getAlici() {
        return alici;
    }

    public double getAgirlikKg() {
        return agirlikKg;
    }

    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikKg * kgBasinaUcret;
    }

    public double ucretHesapla(double indirimYuzdesi) {
        if (indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException(
                    "İndirim yüzdesi 0 ile 50 arasında olmalıdır: " + indirimYuzdesi);
        }
        return ucretHesapla() * (1.0 - indirimYuzdesi / 100.0);
    }

    @Override
    public String toString() {
        return takipNo + " | Gönderen: " + gonderen
                + " | Alıcı: " + alici
                + " | Ağırlık: " + agirlikKg + " kg";
    }

    public final void etiketYazdir() {
        System.out.println("+----------------------------------------+");
        System.out.println("| Takip No : " + takipNo);
        System.out.println("| Alıcı    : " + alici);
        System.out.println("| Ücret    : " + ucretHesapla() + " TL");
        System.out.println("| Teslim   : " + teslimGunu() + " gün");
        System.out.println("+----------------------------------------+");
    }
}
