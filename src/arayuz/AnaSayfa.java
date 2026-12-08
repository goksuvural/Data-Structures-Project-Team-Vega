package arayuz;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import model.Abonelik;
import veriyapilari.DinamikDizi;

public class AnaSayfa {
    private final DinamikDizi abonelikler;
    private final Scanner scanner;

    public AnaSayfa() {
        this.abonelikler = new DinamikDizi();
        this.scanner = new Scanner(System.in);
    }

    public void baslat() {
        boolean calisiyor = true;
        while (calisiyor) {
            menuyuYazdir();
            String secim = scanner.nextLine().trim();

            switch (secim) {
                case "1" -> abonelikEkle();
                case "2" -> abonelikleriListele();
                case "3" -> abonelikAra();
                case "4" -> abonelikSil();
                case "5" -> harcamaOzetiniGoster();
                case "6" -> siradakiOdemeyiGoster();
                case "0" -> {
                    calisiyor = false;
                    System.out.println("Uygulamadan çıkılıyor...");
                }
                default -> System.out.println("Geçersiz seçim, tekrar deneyin");
            }
        }
    }

    private void menuyuYazdir() {
        System.out.println("\n=== ABONELİK TAKİP SİSTEMİ - ANA SAYFA ===");
        System.out.println("1. Abonelik Ekle");
        System.out.println("2. Abonelikleri Listele");
        System.out.println("3. ID ile Abonelik Ara");
        System.out.println("4. ID ile Abonelik Sil");
        System.out.println("5. Harcama Özeti (Aylık / Yıllık / Kategori)");
        System.out.println("6. Sıradaki Ödemeyi Göster");
        System.out.println("0. Çıkış");
        System.out.print("Seçiminiz: ");
    }

    private void abonelikEkle() {
        try {
            System.out.print("Abonelik ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Abonelik Adı: ");
            String ad = scanner.nextLine().trim();

            System.out.print("Kategori: ");
            String kategori = scanner.nextLine().trim();

            System.out.print("Aylık Tutar: ");
            double tutar = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

            System.out.print("Sonraki Ödeme Tarihi (YYYY-MM-DD): ");
            LocalDate tarih = LocalDate.parse(scanner.nextLine().trim());

            System.out.print("Ödeme Günü: ");
            int odemeGunu = Integer.parseInt(scanner.nextLine().trim());

            Abonelik yeni = new Abonelik(id, ad, tutar, odemeGunu, kategori);
            abonelikler.ekle(yeni);
            System.out.println("Abonelik eklendi. Toplam kayıt: " + abonelikler.boyut());
        } catch (NumberFormatException e) {
            System.out.println("Hata: ID veya tutar sayısal olmalıdır.");
        } catch (DateTimeParseException e) {
            System.out.println("Hata: Tarih formatı YYYY-MM-DD olmalıdır (örn. 2026-12-25).");
        }
    }

    private void abonelikleriListele() {
        if (abonelikler.bosMu()) {
            System.out.println("Kayıtlı abonelik bulunmuyor.");
            return;
        }
        Abonelik[] liste = abonelikler.listele();
        for (Abonelik a : liste) {
            System.out.println(a);
        }
    }

    private void abonelikAra() {
        try {
            System.out.print("Aranacak ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Abonelik bulunan = abonelikler.bul(id);
            System.out.println(bulunan != null ? bulunan : "Abonelik bulunamadı.");
        } catch (NumberFormatException e) {
            System.out.println("Hata: ID sayısal bir tam sayı olmalıdır.");
        }
    }

    private void abonelikSil() {
        try {
            System.out.print("Silinecek ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean silindi = abonelikler.sil(id);
            System.out.println(silindi ? "Abonelik silindi." : "Bu ID ile abonelik bulunamadı.");
        } catch (NumberFormatException e) {
            System.out.println("Hata: ID sayısal bir tam sayı olmalıdır.");
        }
    }

    private void harcamaOzetiniGoster() {
        System.out.printf("Aylık Toplam: %.2f%n", abonelikler.aylikToplam());
        System.out.printf("Yıllık Tahmin: %.2f%n", abonelikler.yillikTahmin());
        System.out.print("Kategori toplamı görmek isterseniz kategori adı girin (boş bırakılabilir): ");
        String kategori = scanner.nextLine().trim();
        if (!kategori.isEmpty()) {
            System.out.printf("%s Kategorisi Toplamı: %.2f%n", kategori, abonelikler.kategoriToplami(kategori));
        }
    }

    private void siradakiOdemeyiGoster() {
        Abonelik siradaki = abonelikler.siradakiOdeme(LocalDate.now());
        System.out.println(siradaki != null ? "Sıradaki ödeme: " + siradaki : "Yaklaşan ödeme bulunamadı.");
    }

    public static void main(String[] args) {
        new AnaSayfa().baslat();
    }
}