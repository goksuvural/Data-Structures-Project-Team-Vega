import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import model.Abonelik;
import veriyapilari.MinHeap;

public class TestMinHeap {
    public static void main(String[] args) {
        MinHeap heap = new MinHeap(2);   // küçük kapasite: büyütmeyi de test eder

        heap.ekle(new Abonelik(1, "Netflix", 199.99, 25, "Eğlence"));
        heap.ekle(new Abonelik(2, "Spotify", 59.99, 28, "Müzik"));
        heap.ekle(new Abonelik(3, "YouTube Premium", 79.99, 24, "Eğlence"));
        heap.ekle(new Abonelik(4, "iCloud", 39.99, 26, "Yazılım"));
        heap.ekle(new Abonelik(5, "Adobe", 420, 3, "Yazılım"));

        DateTimeFormatter bicim = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate bugun = LocalDate.now();

        System.out.println("Eleman sayısı: " + heap.boyut());
        System.out.println("En yakın: " + heap.enKucuguGor());

        System.out.println("--- siraliListe (heap boşalmamalı) ---");
        Abonelik[] sirali = heap.siraliListe();
        for (Abonelik a : sirali) {
            LocalDate t = a.sonrakiOdemeTarihi();
            long kalan = ChronoUnit.DAYS.between(bugun, t);
            System.out.println(t.format(bicim) + "  " + a.getAd() + "  (" + kalan + " gün kaldı)");
        }
        System.out.println("siraliListe sonrası boyut: " + heap.boyut() + " (5 olmalı)");

        System.out.println("--- enYakinK(3) ---");
        for (Abonelik a : heap.enYakinK(3)) {
            System.out.println(a.getAd());
        }
        System.out.println("enYakinK(100) eleman sayısı: " + heap.enYakinK(100).length + " (5 olmalı)");
        System.out.println("enYakinK(-1) eleman sayısı: " + heap.enYakinK(-1).length + " (0 olmalı)");

        System.out.println("--- listedenKur ---");
        MinHeap yeni = MinHeap.listedenKur(sirali);
        System.out.println("Yeni heap boyutu: " + yeni.boyut() + ", en yakın: " + yeni.enKucuguGor().getAd());

        System.out.println("--- boş heap ---");
        MinHeap bos = new MinHeap(1);
        System.out.println("enKucuguCikar: " + bos.enKucuguCikar() + " (null olmalı)");
        System.out.println("enKucuguGor: " + bos.enKucuguGor() + " (null olmalı)");
        System.out.println("siraliListe uzunluğu: " + bos.siraliListe().length + " (0 olmalı)");
        System.out.println("listedenKur(null) boyutu: " + MinHeap.listedenKur(null).boyut() + " (0 olmalı)");
    }
}
    

