package veriyapilari;

import model.Abonelik;

public class CiftYonluListe {

    // Her bir abonelik düğümünü ve ileri-geri bağlantılarını tutan iç sınıf
    private class Dugum {
        Abonelik veri;
        Dugum onceki;
        Dugum sonraki;

        Dugum(Abonelik veri) {
            this.veri = veri;
        }
    }

    private Dugum bas;      // Listenin ilk düğümü
    private Dugum son;      // Listenin son düğümü
    private int boyut;      // Listedeki toplam eleman sayısı
    private Dugum imlec;    // Önceki / Sonraki gezintisi için mevcut konumu tutan işaretçi

    public CiftYonluListe() {
        this.bas = null;
        this.son = null;
        this.boyut = 0;
        this.imlec = null;
    }

    // Listenin sonuna O(1) sürede yeni abonelik ekler
    public void ekle(Abonelik a) {
        if (a == null) {
            return; // Null nesne gelirse işlem yapma
        }

        Dugum yeni = new Dugum(a);
        if (bas == null) {
            // Liste boşsa ilk eleman hem baş, hem son, hem de imleç olur
            bas = yeni;
            son = yeni;
            imlec = yeni;
        } else {
            // Dolu listeye sondan bağla
            son.sonraki = yeni;
            yeni.onceki = son;
            son = yeni;
        }
        boyut++;
    }

    // Verilen ID'ye sahip aboneliği bulur ve dört silme durumuna göre listeden çıkarır
    public boolean sil(int id) {
        if (bas == null) {
            return false; // Liste boşsa silinecek eleman yoktur
        }

        Dugum mevcut = bas;
        while (mevcut != null) {
            if (mevcut.veri.getId() == id) {
                // Silinen düğüm imleç ise imleci güvenli bir komşuya kaydır
                if (imlec == mevcut) {
                    imlec = (mevcut.sonraki != null) ? mevcut.sonraki : mevcut.onceki;
                }

                if (mevcut == bas && mevcut == son) {
                    // Durum 1: Listede tek düğüm var
                    bas = null;
                    son = null;
                } else if (mevcut == bas) {
                    // Durum 2: Baş düğüm siliniyor
                    bas = bas.sonraki;
                    bas.onceki = null;
                } else if (mevcut == son) {
                    // Durum 3: Son düğüm siliniyor
                    son = son.onceki;
                    son.sonraki = null;
                } else {
                    // Durum 4: Ortadaki bir düğüm siliniyor
                    mevcut.onceki.sonraki = mevcut.sonraki;
                    mevcut.sonraki.onceki = mevcut.onceki;
                }

                boyut--;
                return true;
            }
            mevcut = mevcut.sonraki;
        }
        return false; // Aranan ID bulunamadı
    }

    // Baştan başlayarak ID'ye göre abonelik arar, bulamazsa null döndürür
    public Abonelik bul(int id) {
        Dugum mevcut = bas;
        while (mevcut != null) {
            if (mevcut.veri.getId() == id) {
                return mevcut.veri;
            }
            mevcut = mevcut.sonraki;
        }
        return null;
    }

    // ID'si eşleşen aboneliğin bilgilerini günceller
    public boolean guncelle(Abonelik guncel) {
        if (guncel == null) {
            return false;
        }

        Dugum mevcut = bas;
        while (mevcut != null) {
            if (mevcut.veri.getId() == guncel.getId()) {
                mevcut.veri = guncel;
                return true;
            }
            mevcut = mevcut.sonraki;
        }
        return false;
    }

    // Baştan sona tüm abonelikleri hazır Java yapısı kullanmadan diziye aktarır
    public Abonelik[] listele() {
        Abonelik[] sonuc = new Abonelik[boyut];
        Dugum mevcut = bas;
        int i = 0;

        while (mevcut != null) {
            sonuc[i] = mevcut.veri;
            mevcut = mevcut.sonraki;
            i++;
        }
        return sonuc;
    }

    public int boyut() {
        return boyut;
    }

    public boolean bosMu() {
        return boyut == 0;
    }

    // --- İmleç İle İleri / Geri Gezinti Metotları ---

    // İmlecin üzerinde durduğu aboneliği döndürür
    public Abonelik simdiki() {
        if (imlec == null) {
            imlec = bas;
        }
        return (imlec != null) ? imlec.veri : null;
    }

    // İmleci bir sonraki düğüme ilerletir; en sondaysa taşmaz ve aynı elemanı döndürür
    public Abonelik sonraki() {
        if (bas == null) {
            return null;
        }
        if (imlec == null) {
            imlec = bas;
        } else if (imlec.sonraki != null) {
            imlec = imlec.sonraki;
        }
        return imlec.veri;
    }

    // İmleci bir önceki düğüme geri alır; en baştaysa taşmaz ve aynı elemanı döndürür
    public Abonelik onceki() {
        if (bas == null) {
            return null;
        }
        if (imlec == null) {
            imlec = bas;
        } else if (imlec.onceki != null) {
            imlec = imlec.onceki;
        }
        return imlec.veri;
    }
}