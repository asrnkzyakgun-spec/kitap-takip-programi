import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);

        // Bir kitabın bütün bilgileri dizilerde aynı sırada tutulur.
        String[] kitapAdlari = new String[50];
        String[] yazarlar = new String[50];
        String[] turler = new String[50];
        int[] sayfaSayilari = new int[50];
        int[] okunanSayfalar = new int[50];
        int kayitSayisi = 0;
        String secim;
        String cizgi = "--------------------------------------------";

        // 0 seçilene kadar menü tekrar açılır.
        anaMenu: do {
            System.out.println();
            System.out.println("============================================");
            System.out.println("           KITAP OKUMA TAKIP PROGRAMI");
            System.out.println("============================================");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitaplari Listele");
            System.out.println("3 - Kitap Adina Gore Ara");
            System.out.println("4 - Okunan Sayfa Guncelle");
            System.out.println("0 - Cikis");
            System.out.println(cizgi);
            System.out.println("Kayit sayisi: " + kayitSayisi + "/" + kitapAdlari.length);
            System.out.print("Seciminiz: ");
            if (!giris.hasNextLine()) {
                System.out.println("Girdi sona erdi. Program kapatildi.");
                break;
            }

            secim = giris.nextLine().trim();

            switch (secim) {
                // 1. Kitap ekleme
                case "1":
                    System.out.println("\n--- KITAP EKLE ---");
                    if (kayitSayisi >= kitapAdlari.length) {
                        System.out.println("Kapasite dolu! Yeni kitap eklenemez.");
                        break;
                    }
                    String[] alanlar = {"Kitap adi", "Yazar", "Tur"};
                    String[] bilgiler = new String[3];
                    boolean bosAlan = false;
                    for (int i = 0; i < alanlar.length; i++) {
                        System.out.print(alanlar[i] + ": ");
                        if (!giris.hasNextLine())
                            break anaMenu;
                        bilgiler[i] = giris.nextLine().trim();
                        if (bilgiler[i].equals("")) {
                            System.out.println(alanlar[i] + " bos birakilamaz. Kayit eklenmedi.");
                            bosAlan = true;
                            break;
                        }
                    }
                    if (bosAlan)
                        break;

                    int toplamSayfa = sayfaOku(giris, "Toplam sayfa sayisi (1-10000): ", 1, 10000,
                            "Sayfa sayisi 1-10000 arasinda olmalidir.");
                    if (toplamSayfa == -1)
                        break anaMenu;
                    int okunan = sayfaOku(giris, "Okunan sayfa sayisi (0-" + toplamSayfa + "): ", 0, toplamSayfa,
                            "Okunan sayfa sayisi gecersiz.");
                    if (okunan == -1)
                        break anaMenu;

                    kitapAdlari[kayitSayisi] = bilgiler[0];
                    yazarlar[kayitSayisi] = bilgiler[1];
                    turler[kayitSayisi] = bilgiler[2];
                    sayfaSayilari[kayitSayisi] = toplamSayfa;
                    okunanSayfalar[kayitSayisi] = okunan;
                    kayitSayisi++;
                    System.out.println("Kitap basariyla eklendi: " + bilgiler[0]);
                    break;

                // 2 ve 3: Listeleme ve arama aynı kayıtları gezer.
                case "2":
                case "3":
                    boolean arama = secim.equals("3");
                    String aranan = "";
                    System.out.println(arama ? "\n--- KITAP ARA ---" : "\n--- KITAP LISTESI ---");
                    if (kayitSayisi == 0) {
                        String mesaj = arama ? "Aranacak kitap kaydi yok." : "Henuz herhangi bir kitap kaydi yok.";
                        System.out.println(mesaj);
                        break;
                    }
                    if (arama) {
                        System.out.print("Aranacak kitap adi: ");
                        if (!giris.hasNextLine())
                            break anaMenu;
                        aranan = giris.nextLine().trim();
                        if (aranan.equals("")) {
                            System.out.println("Arama alani bos birakilamaz.");
                            break;
                        }
                    }
                    boolean bulundu = false;
                    for (int i = 0; i < kayitSayisi; i++) {
                        if (arama && !kitapAdlari[i].equals(aranan))
                            continue;
                        bulundu = true;
                        System.out.println(cizgi);
                        System.out.println("Kayit No: " + (i + 1));
                        System.out.println("Kitap: " + kitapAdlari[i]);
                        System.out.println("Yazar: " + yazarlar[i]);
                        System.out.println("Tur: " + turler[i]);
                        String sayfa = okunanSayfalar[i] + "/" + sayfaSayilari[i];
                        String ek = arama ? "" : " sayfa";
                        System.out.println("Okunan: " + sayfa + ek);
                        if (okunanSayfalar[i] == 0)
                            System.out.println("Durum: Okunacak");
                        else if (okunanSayfalar[i] == sayfaSayilari[i])
                            System.out.println("Durum: Okundu");
                        else
                            System.out.println("Durum: Okunuyor");
                        if (!arama) {
                            int yuzde = okunanSayfalar[i] * 100 / sayfaSayilari[i];
                            System.out.println("Ilerleme: %" + yuzde);
                        }
                    }
                    if (!bulundu) {
                        System.out.println("Aradiginiz kitap bulunamadi.");
                    } else if (!arama) {
                        System.out.println(cizgi);
                        System.out.println("Toplam kitap: " + kayitSayisi);
                    }
                    break;

                // 4. Okunan sayfayı güncelleme
                case "4":
                    System.out.println("\n--- OKUMA ILERLEMESI GUNCELLE ---");
                    if (kayitSayisi == 0) {
                        System.out.println("Guncellenecek kitap kaydi yok.");
                        break;
                    }
                    for (int i = 0; i < kayitSayisi; i++) {
                        System.out.println((i + 1) + " - " + kitapAdlari[i] +
                                " (" + okunanSayfalar[i] + "/" + sayfaSayilari[i] + ")");
                    }
                    System.out.print("Guncellenecek kayit numarasi: ");
                    if (!giris.hasNextLine())
                        break anaMenu;
                    if (!giris.hasNextInt()) {
                        giris.nextLine();
                        System.out.println("Gecersiz kayit numarasi.");
                        break;
                    }
                    int kayitNo = giris.nextInt();
                    giris.nextLine();
                    if (kayitNo < 1 || kayitNo > kayitSayisi) {
                        System.out.println("Bu numaraya ait kitap yok.");
                        break;
                    }
                    // Kullanıcıda kayıt numarası 1, dizide ilk indeks 0'dır.
                    int indeks = kayitNo - 1;
                    System.out.print("Yeni okunan sayfa sayisi (0-" + sayfaSayilari[indeks] + "): ");
                    if (!giris.hasNextLine())
                        break anaMenu;
                    if (!giris.hasNextInt()) {
                        giris.nextLine();
                        System.out.println("Lutfen bir tam sayi giriniz.");
                        break;
                    }
                    int yeniOkunan = giris.nextInt();
                    giris.nextLine();
                    if (yeniOkunan < 0 || yeniOkunan > sayfaSayilari[indeks]) {
                        System.out.println("Gecersiz sayfa sayisi. Degisiklik yapilmadi.");
                    } else {
                        okunanSayfalar[indeks] = yeniOkunan;
                        System.out.println("Okuma ilerlemesi guncellendi.");
                    }
                    break;

                case "0":
                    System.out.println("Kitap takip programi kapatildi. Iyi okumalar!");
                    break;

                default:
                    System.out.println("Gecersiz secim! Lutfen menudeki numaralardan birini giriniz.");
                    break;
            }
        } while (!secim.equals("0"));

        giris.close();
    }

    // Geçerli sayı girilene kadar tekrar sorar. Girdi biterse -1 döndürür.
    static int sayfaOku(Scanner giris, String soru, int alt, int ust, String uyari) {
        while (true) {
            System.out.print(soru);
            if (!giris.hasNextLine())
                return -1;
            if (giris.hasNextInt()) {
                int sayi = giris.nextInt();
                giris.nextLine();
                if (sayi >= alt && sayi <= ust)
                    return sayi;
                System.out.println(uyari);
            } else {
                giris.nextLine();
                System.out.println("Lutfen bir tam sayi giriniz.");
            }
        }
    }
}
