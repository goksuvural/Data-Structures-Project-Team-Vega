package veriyapilari;

import model.Abonelik;

public class MinHeap {
    private Abonelik[] dizi;
    private int boyut;

    public MinHeap(int kapasite) {
        if (kapasite < 1) {
            kapasite = 1;                 // 0 kapasite büyütmeyi bozar
        }
        dizi = new Abonelik[kapasite];
        boyut = 0;
    }

    // ---- Yardımcı metotlar ----
    private int ebeveyn(int i) { return (i - 1) / 2; }
    private int solCocuk(int i) { return 2 * i + 1; }
    private int sagCocuk(int i) { return 2 * i + 2; }

    // a, b'den ÖNCE mi ödenecek? (karşılaştırma ölçütü: sonraki ödeme tarihi)
    private boolean oncemi(Abonelik a, Abonelik b) {
        return a.sonrakiOdemeTarihi().isBefore(b.sonrakiOdemeTarihi());
    }

    private void takas(int i, int j) {
        Abonelik gecici = dizi[i];
        dizi[i] = dizi[j];
        dizi[j] = gecici;
    }

    private void kapasiteBuyut() {
        Abonelik[] yeni = new Abonelik[dizi.length * 2];
        for (int i = 0; i < boyut; i++) {
            yeni[i] = dizi[i];
        }
        dizi = yeni;
    }

    // ---- Ana metotlar ----
    public void ekle(Abonelik a) {
        if (a == null) {
            return;
        }
        if (boyut == dizi.length) {
            kapasiteBuyut();
        }
        dizi[boyut] = a;          // sona koy
        yukariTasi(boyut);        // yerine oturt
        boyut++;
    }

    private void yukariTasi(int i) {
        while (i > 0 && oncemi(dizi[i], dizi[ebeveyn(i)])) {
            takas(i, ebeveyn(i));
            i = ebeveyn(i);
        }
    }

    public Abonelik enKucuguCikar() {
        if (bosMu()) {
            return null;
        }
        Abonelik en = dizi[0];            // çıkarılacak kök
        dizi[0] = dizi[boyut - 1];        // son elemanı köke al
        dizi[boyut - 1] = null;           // eski yeri temizle
        boyut--;
        if (boyut > 0) {
            asagiTasi(0);
        }
        return en;
    }

    private void asagiTasi(int i) {
        while (true) {
            int sol = solCocuk(i);
            int sag = sagCocuk(i);
            int kucuk = i;

            if (sol < boyut && oncemi(dizi[sol], dizi[kucuk])) {
                kucuk = sol;
            }
            if (sag < boyut && oncemi(dizi[sag], dizi[kucuk])) {
                kucuk = sag;
            }
            if (kucuk == i) {
                break;                    // kural sağlandı, dur
            }
            takas(i, kucuk);
            i = kucuk;
        }
    }

    public Abonelik enKucuguGor() {
        if (bosMu()) {
            return null;
        }
        return dizi[0];
    }

    public int boyut() { return boyut; }
    public boolean bosMu() { return boyut == 0; }
    // ---- Yaklaşan Ödemeler sayfası için ek metotlar ----

    // Heap'in birebir kopyasını döndürür. Asıl heap bozulmaz.
    public MinHeap kopyala() {
        MinHeap k = new MinHeap(dizi.length);
        for (int i = 0; i < boyut; i++) {
            k.dizi[i] = dizi[i];          // aynı sınıfın içinde olduğumuz için private alana erişebiliriz
        }
        k.boyut = boyut;
        return k;
    }

    // Tüm abonelikleri en yakın tarihten en uzağa sıralı verir. Asıl heap boşalmaz.
    public Abonelik[] siraliListe() {
        MinHeap k = kopyala();             // kopyayı boşaltıyoruz, asıl heap'e dokunmuyoruz
        Abonelik[] sonuc = new Abonelik[boyut];
        int i = 0;
        while (!k.bosMu()) {
            sonuc[i++] = k.enKucuguCikar();
        }
        return sonuc;
    }

    // En yakın k ödemeyi verir. k, eleman sayısından büyükse hepsini verir.
    public Abonelik[] enYakinK(int k) {
        if (k < 0) {
            k = 0;
        }
        if (k > boyut) {
            k = boyut;
        }
        MinHeap kopya = kopyala();
        Abonelik[] sonuc = new Abonelik[k];
        for (int i = 0; i < k; i++) {
            sonuc[i] = kopya.enKucuguCikar();
        }
        return sonuc;
    }

    // Bir abonelik dizisinden yeni heap kurar. Sayfa her açıldığında bununla başlayacağız.
    public static MinHeap listedenKur(Abonelik[] kaynak) {
        if (kaynak == null) {
            return new MinHeap(1);
        }
        MinHeap h = new MinHeap(Math.max(kaynak.length, 1));
        for (int i = 0; i < kaynak.length; i++) {
            if (kaynak[i] != null) {       // listedeki boş hücreleri atla
                h.ekle(kaynak[i]);
            }
        }
        return h;
    }
}
