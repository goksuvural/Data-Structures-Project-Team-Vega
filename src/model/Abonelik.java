
package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Abonelik {
    private int id;
    private String ad;
    private double tutar;
    private int odemeGunu;
    private String kategori;

    // Constructor: geçersiz bilgiyle nesne oluşturmayı engeller
    public Abonelik(int id, String ad, double tutar, int odemeGunu, String kategori) {
        if (ad == null || ad.trim().isEmpty()) {
            throw new IllegalArgumentException("Abonelik adı boş olamaz.");
        }
        if (Double.isNaN(tutar) || Double.isInfinite(tutar) || tutar <= 0) {
            throw new IllegalArgumentException("Tutar 0'dan büyük olmalıdır.");
        }
        if (!gunGecerliMi(odemeGunu)) {
            throw new IllegalArgumentException(
                    "Ödeme günü " + Sabitler.MIN_ODEME_GUNU + " ile " + Sabitler.MAX_ODEME_GUNU + " arasında olmalıdır."
            );
        }

        this.id = id;
        this.ad = ad.trim();
        this.tutar = tutar;
        this.odemeGunu = odemeGunu;
        // Kategori boş gelirse Sabitler.KATEGORI_DIGER ("Diğer") kabul edilir
        this.kategori = (kategori == null || kategori.trim().isEmpty())
                ? Sabitler.KATEGORI_DIGER
                : kategori.trim();
    }

    // Formlar da aynı kuralı kullanabilsin diye dışarıya açık küçük yardımcı
    public static boolean gunGecerliMi(int gun) {
        return gun >= Sabitler.MIN_ODEME_GUNU && gun <= Sabitler.MAX_ODEME_GUNU;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public double getTutar() { return tutar; }
    public int getOdemeGunu() { return odemeGunu; }
    public String getKategori() { return kategori; }

    // Yaklaşan ödemeler kısmında kullanılır.
    public LocalDate sonrakiOdemeTarihi() {
        LocalDate bugun = LocalDate.now();
        int hedefGun = Math.min(this.odemeGunu, bugun.lengthOfMonth());
        LocalDate aday = bugun.withDayOfMonth(hedefGun);
        if (aday.isBefore(bugun)) {
            LocalDate sonrakiAy = bugun.plusMonths(1);
            int sonrakiAyGun = Math.min(this.odemeGunu, sonrakiAy.lengthOfMonth());
            aday = sonrakiAy.withDayOfMonth(sonrakiAyGun);
        }
        return aday;
    }

    @Override
    public String toString() {
        return ad + " - " + tutar + " TL - " + sonrakiOdemeTarihi();
    }

    public long kalanGun(LocalDate bugun) {
        LocalDate hedef = sonrakiOdemeTarihi();
        if (bugun == null || hedef == null) {
            return Long.MAX_VALUE;
        }
        return ChronoUnit.DAYS.between(bugun, hedef);
    }
}