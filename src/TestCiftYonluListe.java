import model.Abonelik;
import veriyapilari.CiftYonluListe;

public class TestCiftYonluListe {

    public static void main(String[] args) {
        CiftYonluListe liste = new CiftYonluListe();

        // 1. Test: Boş listede sil, bul ve simdiki metotları çökmüyor mu?
        System.out.println("--- 1. Boş Liste Testi ---");
        System.out.println("Boşta sil(1): " + liste.sil(1));             // false beklenir
        System.out.println("Boşta bul(1): " + liste.bul(1));             // null beklenir
        System.out.println("Boşta simdiki(): " + liste.simdiki());       // null beklenir
        System.out.println("Boş mu?: " + liste.bosMu());                 // true beklenir

        // 2. Test: 4 eleman ekle, baştan, sondan ve ortadan sil
        System.out.println("\n--- 2. Ekleme ve Silme Durumları ---");
        liste.ekle(new Abonelik(1, "Netflix", 199.99, 25, "Eğlence"));
        liste.ekle(new Abonelik(2, "Spotify", 59.99, 28, "Müzik"));
        liste.ekle(new Abonelik(3, "YouTube", 79.99, 24, "Eğlence"));
        liste.ekle(new Abonelik(4, "iCloud", 39.99, 26, "Yazılım"));
        sirayiYazdir("4 eleman eklendi", liste);

        // Baştakini sil (ID: 1 - Netflix)
        liste.sil(1);
        sirayiYazdir("Baştaki (1) silindi", liste);

        // Sondakini sil (ID: 4 - iCloud)
        liste.sil(4);
        sirayiYazdir("Sondaki (4) silindi", liste);

        // Ortadakini test etmek için yeni eleman ekleyip ortadakini (ID: 3 - YouTube) sil
        liste.ekle(new Abonelik(5, "Adobe", 420.00, 3, "Yazılım"));
        sirayiYazdir("Sona 5 eklendi", liste);
        liste.sil(3);
        sirayiYazdir("Ortadaki (3) silindi", liste);

        // 3. Test: Silme sonrası onceki() ve sonraki() ile ileri-geri gezinti
        System.out.println("\n--- 3. İleri - Geri Gezinti Testi ---");
        System.out.println("Şimdiki: " + liste.simdiki().getAd());       // Spotify
        System.out.println("Sonraki: " + liste.sonraki().getAd());       // Adobe
        System.out.println("Sonda tekrar sonraki (taşmamalı): " + liste.sonraki().getAd()); // Adobe
        System.out.println("Önceki (başa dönmeli): " + liste.onceki().getAd()); // Spotify

        // 4. Test: Tek elemanlı listede silince liste tamamen boşalıyor mu?
        System.out.println("\n--- 4. Tek Eleman Silme Testi ---");
        liste.sil(2); // Geriye sadece ID: 5 (Adobe) kaldı
        System.out.println("Tek eleman kaldı, boyut: " + liste.boyut()); // 1
        liste.sil(5); // Son elemanı da sil
        System.out.println("Son eleman silindi, boyut: " + liste.boyut()); // 0
        System.out.println("Boş mu?: " + liste.bosMu());                 // true
        System.out.println("Silme sonrası simdiki(): " + liste.simdiki()); // null
    }

    private static void sirayiYazdir(String baslik, CiftYonluListe liste) {
        System.out.print(baslik + " (Boyut: " + liste.boyut() + ") -> [ ");
        for (Abonelik a : liste.listele()) {
            System.out.print(a.getId() + ":" + a.getAd() + " ");
        }
        System.out.println("]");
    }
}