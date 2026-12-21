public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | Mert Alibaş | 250053432");
        System.out.println();

        // Soyut sınıftan doğrudan nesne üretilemez (derleme hatası verir):
        // Gonderi hataliGonderi = new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0);

        Gonderi[] gonderiler = {
                new StandartGonderi("KG100101", "Ahmet Yılmaz", "Deniz Kaya", 4.0),
                new StandartGonderi("KG100102", "Elif Demir", "Can Aydın", 10.0),
                new EkspresGonderi("KG200201", "Mert Alibaş", "Zeynep Ak", 2.0, true),
                new EkspresGonderi("KG200202", "Selin Koç", "Burak Şen", 5.0, false),
                new SogukZincirGonderi("KG300301", "Eczane Plus", "Alanya Tıp", 3.0, -10),
                new SogukZincirGonderi("KG300302", "Taze Gıda", "Sahil Market", 6.0, 4),
                new UluslararasiGonderi("KG400401", "Akdeniz Tekstil", "Berlin GmbH", 8.0, "Almanya", 120.0),
                new UluslararasiGonderi("KG400402", "Toros Optik", "London Ltd", 2.0, "İngiltere", 75.0)
        };

        // 3. Tek döngüyle (instanceof olmadan) etiket yazdırma
        for (Gonderi mevcutGonderi : gonderiler) {
            mevcutGonderi.etiketYazdir();
        }

        // 4. Toplam ciro, en pahalı gönderi ve ortalama teslim günü
        double toplamCiro = 0.0;
        int toplamTeslimGunu = 0;
        Gonderi enPahaliGonderi = gonderiler[0];

        for (Gonderi mevcutGonderi : gonderiler) {
            double gonderiUcreti = mevcutGonderi.ucretHesapla();
            toplamCiro += gonderiUcreti;
            toplamTeslimGunu += mevcutGonderi.teslimGunu();
            if (gonderiUcreti > enPahaliGonderi.ucretHesapla()) {
                enPahaliGonderi = mevcutGonderi;
            }
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;
        System.out.println();
        System.out.println("Toplam ciro          : " + toplamCiro + " TL");
        System.out.println("En pahalı gönderi    : " + enPahaliGonderi.getTakipNo()
                + " (" + enPahaliGonderi.ucretHesapla() + " TL)");
        System.out.println("Ortalama teslim günü : " + ortalamaTeslimGunu + " gün");

        // 5. instanceof ve downcast ile aynı gün ekspres gönderi sayısı
        int ayniGunEkspresSayisi = 0;
        for (Gonderi mevcutGonderi : gonderiler) {
            if (mevcutGonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) mevcutGonderi;
                if (ekspres.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Aynı gün ekspres sayısı : " + ayniGunEkspresSayisi);

        // 6. Aşırı yüklenmiş ucretHesapla(15) ile %15 indirimli ücret
        Gonderi seciliGonderi = gonderiler[2];
        System.out.println(seciliGonderi.getTakipNo() + " %15 indirimli ücret : "
                + seciliGonderi.ucretHesapla(15) + " TL");
    }
}
