import java.util.Scanner;
import java.util.Locale;

public class Main {
    static Scanner giris = new Scanner(System.in);
    static Kitap[] kitaplar = new Kitap[50];
    static int kayitSayisi = 0;

    static class Kitap {
        String ad;
        String yazar;
        String tur;
        int sayfa;
        int okunan;

        Kitap(String ad, String yazar, String tur, int sayfa, int okunan) {
            this.ad = ad;
            this.yazar = yazar;
            this.tur = tur;
            this.sayfa = sayfa;
            this.okunan = okunan;
        }

        String durum() {
            if (okunan == 0) return "Okunacak";
            if (okunan == sayfa) return "Okundu";
            return "Okunuyor";
        }

        int yuzde() {
            return okunan * 100 / sayfa;
        }
    }

    public static void main(String[] args) {
        boolean acik = true;
        do {
            menuGoster();
            if (!giris.hasNextLine()) break;
            String secim = giris.nextLine().trim();
            switch (secim) {
                case "1": kitapEkle(); break;
                case "2": listele(); break;
                case "3": ara(); break;
                case "4": guncelle(); break;
                case "5": istatistik(); break;
                case "6": kitapSil(); break;
                case "7": durumaGoreListele(); break;
                case "8": yazarTurAra(); break;
                case "0": acik = false; break;
                default: System.out.println("Gecersiz secim! Lutfen menudeki numaralardan birini giriniz.");
            }
        } while (acik);
        System.out.println("Kitap takip programi kapatildi. Iyi okumalar!");
        giris.close();
    }

    static void menuGoster() {
        System.out.println("\n============================================");
        System.out.println("        KITAP OKUMA TAKIP PROGRAMI - B");
        System.out.println("============================================");
        System.out.println("1 - Kitap Ekle");
        System.out.println("2 - Kitaplari Listele");
        System.out.println("3 - Kitap Adina Gore Ara");
        System.out.println("4 - Okunan Sayfa Guncelle");
        System.out.println("5 - Okuma Istatistikleri");
        System.out.println("6 - Kitap Sil");
        System.out.println("7 - Okuma Durumuna Gore Listele");
        System.out.println("8 - Ayrintili Arama ve Siralama");
        System.out.println("0 - Cikis");
        System.out.println("--------------------------------------------");
        System.out.println("Kayit sayisi: " + kayitSayisi + "/" + kitaplar.length);
        System.out.print("Seciminiz: ");
    }

    static String metinOku(String mesaj) {
        System.out.print(mesaj);
        if (!giris.hasNextLine()) return "";
        return giris.nextLine().trim();
    }

    static int sayiOku(String mesaj, int min, int max, String aralikHatasi) {
        while (true) {
            System.out.print(mesaj);
            if (!giris.hasNextLine()) return -1;
            try {
                int sayi = Integer.parseInt(giris.nextLine().trim());
                if (sayi >= min && sayi <= max) return sayi;
                System.out.println(aralikHatasi);
            } catch (NumberFormatException e) {
                System.out.println("Lutfen bir tam sayi giriniz.");
            }
        }
    }

    static void kitapEkle() {
        System.out.println("\n--- KITAP EKLE ---");
        if (kayitSayisi >= kitaplar.length) {
            System.out.println("Kapasite dolu! Yeni kitap eklenemez.");
            return;
        }
        String ad = metinOku("Kitap adi: ");
        if (ad.isEmpty()) {
            System.out.println("Kitap adi bos birakilamaz. Kayit eklenmedi.");
            return;
        }
        String yazar = metinOku("Yazar: ");
        if (yazar.isEmpty()) {
            System.out.println("Yazar bos birakilamaz. Kayit eklenmedi.");
            return;
        }
        String tur = metinOku("Tur: ");
        if (tur.isEmpty()) {
            System.out.println("Tur bos birakilamaz. Kayit eklenmedi.");
            return;
        }

        int sayfa = sayiOku("Toplam sayfa sayisi (1-10000): ", 1, 10000,
                "Sayfa sayisi 1-10000 arasinda olmalidir.");
        if (sayfa == -1) return;
        int okunan = sayiOku("Okunan sayfa sayisi (0-" + sayfa + "): ", 0, sayfa,
                "Okunan sayfa sayisi gecersiz.");
        if (okunan == -1) return;

        kitaplar[kayitSayisi++] = new Kitap(ad, yazar, tur, sayfa, okunan);
        System.out.println("Kitap basariyla eklendi: " + ad);
    }

    static void yazdir(int i) {
        Kitap k = kitaplar[i];
        System.out.println("--------------------------------------------");
        System.out.println("Kayit No: " + (i + 1));
        System.out.println("Kitap: " + k.ad);
        System.out.println("Yazar: " + k.yazar);
        System.out.println("Tur: " + k.tur);
        System.out.println("Okunan: " + k.okunan + "/" + k.sayfa + " sayfa");
        System.out.println("Durum: " + k.durum());
        System.out.println("Ilerleme: %" + k.yuzde());
    }

    static void listele() {
        System.out.println("\n--- KITAP LISTESI ---");
        if (kayitSayisi == 0) {
            System.out.println("Henuz herhangi bir kitap kaydi yok.");
            return;
        }
        for (int i = 0; i < kayitSayisi; i++) yazdir(i);
        System.out.println("--------------------------------------------");
        System.out.println("Toplam kitap: " + kayitSayisi);
    }

    static void ara() {
        System.out.println("\n--- KITAP ARA ---");
        if (kayitSayisi == 0) {
            System.out.println("Aranacak kitap kaydi yok.");
            return;
        }
        String aranan = metinOku("Aranacak kitap adi: ");
        if (aranan.isEmpty()) {
            System.out.println("Arama alani bos birakilamaz.");
            return;
        }
        int bulunan = 0;
        for (int i = 0; i < kayitSayisi; i++) {
            if (kitaplar[i].ad.toLowerCase(Locale.ROOT).contains(aranan.toLowerCase(Locale.ROOT))) {
                yazdir(i);
                bulunan++;
            }
        }
        if (bulunan == 0) System.out.println("Aradiginiz kitap bulunamadi.");
    }

    static void guncelle() {
        System.out.println("\n--- OKUMA ILERLEMESI GUNCELLE ---");
        if (kayitSayisi == 0) {
            System.out.println("Guncellenecek kitap kaydi yok.");
            return;
        }
        for (int i = 0; i < kayitSayisi; i++) {
            Kitap k = kitaplar[i];
            System.out.println((i + 1) + " - " + k.ad + " (" + k.okunan + "/" + k.sayfa + ")");
        }
        int no;
        try {
            no = Integer.parseInt(metinOku("Guncellenecek kayit numarasi: "));
        } catch (NumberFormatException e) {
            System.out.println("Gecersiz kayit numarasi.");
            return;
        }
        if (no < 1 || no > kayitSayisi) {
            System.out.println("Bu numaraya ait kitap yok.");
            return;
        }
        Kitap k = kitaplar[no - 1];
        try {
            int yeni = Integer.parseInt(metinOku("Yeni okunan sayfa sayisi (0-" + k.sayfa + "): "));
            if (yeni < 0 || yeni > k.sayfa) {
                System.out.println("Gecersiz sayfa sayisi. Degisiklik yapilmadi.");
                return;
            }
            k.okunan = yeni;
            System.out.println("Okuma ilerlemesi guncellendi.");
        } catch (NumberFormatException e) {
            System.out.println("Lutfen bir tam sayi giriniz.");
        }
    }

    static void istatistik() {
        System.out.println("\n--- OKUMA ISTATISTIKLERI ---");
        if (kayitSayisi == 0) {
            System.out.println("Istatistik icin henuz kitap eklenmedi.");
            return;
        }
        int okunacak = 0, okunuyor = 0, okundu = 0, toplam = 0, okunan = 0;
        for (int i = 0; i < kayitSayisi; i++) {
            Kitap k = kitaplar[i];
            toplam += k.sayfa;
            okunan += k.okunan;
            if (k.okunan == 0) okunacak++;
            else if (k.okunan == k.sayfa) okundu++;
            else okunuyor++;
        }
        System.out.println("Toplam kitap: " + kayitSayisi);
        System.out.println("Okunacak: " + okunacak);
        System.out.println("Okunuyor: " + okunuyor);
        System.out.println("Okundu: " + okundu);
        System.out.println("Toplam sayfa: " + toplam);
        System.out.println("Okunan sayfa: " + okunan);
        System.out.println("Kalan sayfa: " + (toplam - okunan));
        System.out.println("Genel okuma ilerlemesi: %" + (okunan * 100 / toplam));
    }
    static void kitapSil() {
        System.out.println("\n--- KITAP SIL ---");
        if (kayitSayisi == 0) {
            System.out.println("Silinecek kitap kaydi yok.");
            return;
        }
        for (int i = 0; i < kayitSayisi; i++) {
            System.out.println((i + 1) + " - " + kitaplar[i].ad);
        }
        int no;
        try {
            no = Integer.parseInt(metinOku("Silinecek kayit numarasi: "));
        } catch (NumberFormatException e) {
            System.out.println("Gecersiz kayit numarasi.");
            return;
        }
        if (no < 1 || no > kayitSayisi) {
            System.out.println("Bu numaraya ait kitap yok.");
            return;
        }
        String onay = metinOku("Silmek istiyor musunuz? (E/H): ");
        if (!onay.equalsIgnoreCase("E")) {
            System.out.println("Silme iptal edildi.");
            return;
        }
        String ad = kitaplar[no - 1].ad;
        // Silinen kayittan sonraki elemanlari birer sola kaydir.
        for (int i = no - 1; i < kayitSayisi - 1; i++) {
            kitaplar[i] = kitaplar[i + 1];
        }
        kayitSayisi--;
        kitaplar[kayitSayisi] = null;
        System.out.println("Kitap silindi: " + ad);
    }

    static void durumaGoreListele() {
        System.out.println("\n--- OKUMA DURUMU FILTRESI ---");
        if (kayitSayisi == 0) {
            System.out.println("Filtrelenecek kitap kaydi yok.");
            return;
        }
        System.out.println("1 - Okunacak\n2 - Okunuyor\n3 - Okundu");
        String secim = metinOku("Durum seciniz: ");
        String durum;
        switch (secim) {
            case "1": durum = "Okunacak"; break;
            case "2": durum = "Okunuyor"; break;
            case "3": durum = "Okundu"; break;
            default: System.out.println("Gecersiz durum secimi."); return;
        }
        int bulunan = 0;
        for (int i = 0; i < kayitSayisi; i++) {
            if (kitaplar[i].durum().equals(durum)) {
                yazdir(i);
                bulunan++;
            }
        }
        System.out.println("Bulunan kitap: " + bulunan);
        if (bulunan == 0) System.out.println("Bu durumda kitap bulunamadi.");
    }

    static void yazarTurAra() {
        System.out.println("\n--- AYRINTILI ARAMA VE SIRALAMA ---");
        if (kayitSayisi == 0) {
            System.out.println("Aranacak kitap kaydi yok.");
            return;
        }
        System.out.println("1 - Yazar\n2 - Tur\n3 - Kitap adina gore A-Z\n4 - Kalan sayfaya gore artan");
        String secim = metinOku("Arama veya siralama seciniz: ");
        if (secim.equals("3") || secim.equals("4")) {
            siraliListele(secim.equals("3"));
            return;
        }
        if (!secim.equals("1") && !secim.equals("2")) {
            System.out.println("Gecersiz arama alani.");
            return;
        }
        String aranan = metinOku("Aranacak kelime: ").toLowerCase(Locale.ROOT);
        if (aranan.isEmpty()) {
            System.out.println("Arama alani bos birakilamaz.");
            return;
        }
        int bulunan = 0;
        for (int i = 0; i < kayitSayisi; i++) {
            String deger = secim.equals("1") ? kitaplar[i].yazar : kitaplar[i].tur;
            if (deger.toLowerCase(Locale.ROOT).contains(aranan)) {
                yazdir(i);
                bulunan++;
            }
        }
        System.out.println("Bulunan kitap: " + bulunan);
        if (bulunan == 0) System.out.println("Aradiginiz kitap bulunamadi.");
    }
    static void siraliListele(boolean alfabetik) {
        // Asil kitap dizisinin sirasi degismez; sadece indeksler siralanir.
        int[] sira = new int[kayitSayisi];
        for (int i = 0; i < kayitSayisi; i++) sira[i] = i;
        for (int i = 0; i < kayitSayisi - 1; i++) {
            int kucuk = i;
            for (int j = i + 1; j < kayitSayisi; j++) {
                Kitap a = kitaplar[sira[j]];
                Kitap b = kitaplar[sira[kucuk]];
                if (alfabetik) {
                    if (a.ad.compareToIgnoreCase(b.ad) < 0) kucuk = j;
                } else {
                    if (a.sayfa - a.okunan < b.sayfa - b.okunan) kucuk = j;
                }
            }
            int gecici = sira[i];
            sira[i] = sira[kucuk];
            sira[kucuk] = gecici;
        }
        System.out.println(alfabetik ? "--- A-Z SIRALI LISTE ---" : "--- KALAN SAYFAYA GORE LISTE ---");
        for (int i = 0; i < kayitSayisi; i++) {
            yazdir(sira[i]);
            Kitap k = kitaplar[sira[i]];
            System.out.println("Kalan sayfa: " + (k.sayfa - k.okunan));
        }
    }
}
