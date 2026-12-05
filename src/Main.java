
import model.Abonelik;
import model.Odeme;
import model.Sabitler;
import veriyapilari.CiftYonluListe;

public class Main {
    public static void main(String[] args) {
        System.out.println("Abonelik Takip projesi baslatildi.");

        // Ornek bir abonelik ve kategori kontrolu
        Abonelik deneme = new Abonelik(1, "Spotify", 99.99, 15, Sabitler.KATEGORI_MUZIK);
        System.out.println("Abonelik: " + deneme.getAd() + " | Sonraki odeme: " + deneme.sonrakiOdemeTarihi());

        // DinamikDizi ve CiftYonluListe temel denemesi
       
        CiftYonluListe liste = new CiftYonluListe();
        liste.ekle(deneme);
        System.out.println("CiftYonluListe boyut: " + liste.boyut());

        Odeme odeme = new Odeme(1, deneme.getId(), deneme.getAd(), deneme.getTutar(), deneme.sonrakiOdemeTarihi());
        System.out.println("Odeme kaydi olusturuldu: " + odeme.getAbonelikAdi());
    }
}

