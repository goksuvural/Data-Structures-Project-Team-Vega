
    import model.Abonelik;

public class TestAbonelik {

    public static void main(String[] args) {
        deneme("Geçerli abonelik", 1, "Netflix", 199.99, 25);
        deneme("Gün 0", 2, "Netflix", 199.99, 0);
        deneme("Gün 29", 3, "Netflix", 198.99, 29);
        deneme("Gün 31", 4, "Netflix", 199.99, 31);
        deneme("Uç değer gün 1", 5, "Netflix", 199.99, 1);
        deneme("Uç değer gün 28", 6, "Netflix", 199.99, 28);
        deneme("Negatif tutar", 7, "Netflix", -5, 10);
        deneme("Sıfır tutar", 8, "Netflix", 0, 10);
        deneme("Boş ad", 9, "   ", 50, 10);
        deneme("null ad", 10, null, 50, 10);
    }

    private static void deneme(String baslik, int id, String ad, double tutar, int gun) {
        try {
            Abonelik a = new Abonelik(id, ad, tutar, gun, "Eğlence");
            System.out.println(baslik + " -> KABUL EDİLDİ: " + a.getAd() + ", gün " + a.getOdemeGunu());
        } catch (IllegalArgumentException e) {
            System.out.println(baslik + " -> REDDEDİLDİ: " + e.getMessage());
        }
    }
}

