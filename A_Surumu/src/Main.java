import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);

        // Her kitabın bilgileri aynı indekslerde tutulur.
        String[] kitapAdlari = new String[50];
        String[] yazarlar = new String[50];
        String[] turler = new String[50];
        int[] sayfaSayilari = new int[50];
        int[] okunanSayfalar = new int[50];

        int kayitSayisi = 0;
        String secim;

        do {
            System.out.println();
            System.out.println("============================================");
            System.out.println("           KITAP OKUMA TAKIP PROGRAMI");
            System.out.println("============================================");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitaplari Listele");
            System.out.println("3 - Kitap Adina Gore Ara");
            System.out.println("4 - Okunan Sayfa Guncelle");
            System.out.println("5 - Okuma Istatistikleri");
            System.out.println("0 - Cikis");
            System.out.println("--------------------------------------------");
            System.out.println("Kayit sayisi: " + kayitSayisi + "/" + kitapAdlari.length);
            System.out.print("Seciminiz: ");

            if (!giris.hasNextLine()) {
                System.out.println("Girdi sona erdi. Program kapatildi.");
                break;
            }

            secim = giris.nextLine().trim();

            switch (secim) {
                case "1":
                    System.out.println("\n--- KITAP EKLE ---");

                    // Dizi doluysa yeni bilgi istemeden menüye dönülür.
                    if (kayitSayisi >= kitapAdlari.length) {
                        System.out.println("Kapasite dolu! Yeni kitap eklenemez.");
                        break;
                    }

                    System.out.print("Kitap adi: ");
                    if (!giris.hasNextLine()) {
                        giris.close();
                        return;
                    }
                    String kitapAdi = giris.nextLine().trim();

                    if (kitapAdi.equals("")) {
                        System.out.println("Kitap adi bos birakilamaz. Kayit eklenmedi.");
                        break;
                    }

                    System.out.print("Yazar: ");
                    if (!giris.hasNextLine()) {
                        giris.close();
                        return;
                    }
                    String yazar = giris.nextLine().trim();

                    if (yazar.equals("")) {
                        System.out.println("Yazar bos birakilamaz. Kayit eklenmedi.");
                        break;
                    }

                    System.out.print("Tur: ");
                    if (!giris.hasNextLine()) {
                        giris.close();
                        return;
                    }
                    String tur = giris.nextLine().trim();

                    if (tur.equals("")) {
                        System.out.println("Tur bos birakilamaz. Kayit eklenmedi.");
                        break;
                    }

                    int toplamSayfa = 0;
                    boolean sayfaGecerli = false;

                    while (!sayfaGecerli) {
                        System.out.print("Toplam sayfa sayisi (1-10000): ");

                        if (!giris.hasNextLine()) {
                            giris.close();
                            return;
                        }

                        if (giris.hasNextInt()) {
                            toplamSayfa = giris.nextInt();
                            giris.nextLine();

                            if (toplamSayfa >= 1 && toplamSayfa <= 10000) {
                                sayfaGecerli = true;
                            } else {
                                System.out.println("Sayfa sayisi 1-10000 arasinda olmalidir.");
                            }
                        } else {
                            giris.nextLine();
                            System.out.println("Lutfen bir tam sayi giriniz.");
                        }
                    }

                    int okunan = 0;
                    boolean okunanGecerli = false;

                    while (!okunanGecerli) {
                        System.out.print("Okunan sayfa sayisi (0-" + toplamSayfa + "): ");

                        if (!giris.hasNextLine()) {
                            giris.close();
                            return;
                        }

                        if (giris.hasNextInt()) {
                            okunan = giris.nextInt();
                            giris.nextLine();

                            if (okunan >= 0 && okunan <= toplamSayfa) {
                                okunanGecerli = true;
                            } else {
                                System.out.println("Okunan sayfa sayisi gecersiz.");
                            }
                        } else {
                            giris.nextLine();
                            System.out.println("Lutfen bir tam sayi giriniz.");
                        }
                    }

                    // Tüm bilgiler doğrulandıktan sonra kayıt yapılır.
                    kitapAdlari[kayitSayisi] = kitapAdi;
                    yazarlar[kayitSayisi] = yazar;
                    turler[kayitSayisi] = tur;
                    sayfaSayilari[kayitSayisi] = toplamSayfa;
                    okunanSayfalar[kayitSayisi] = okunan;

                    kayitSayisi++;

                    System.out.println("Kitap basariyla eklendi: " + kitapAdi);
                    break;

                case "2":
                    System.out.println("\n--- KITAP LISTESI ---");

                    if (kayitSayisi == 0) {
                        System.out.println("Henuz herhangi bir kitap kaydi yok.");
                    } else {
                        for (int i = 0; i < kayitSayisi; i++) {
                            String durum;

                            if (okunanSayfalar[i] == 0) {
                                durum = "Okunacak";
                            } else if (okunanSayfalar[i] == sayfaSayilari[i]) {
                                durum = "Okundu";
                            } else {
                                durum = "Okunuyor";
                            }

                            int yuzde = okunanSayfalar[i] * 100 / sayfaSayilari[i];

                            System.out.println("--------------------------------------------");
                            System.out.println("Kayit No: " + (i + 1));
                            System.out.println("Kitap: " + kitapAdlari[i]);
                            System.out.println("Yazar: " + yazarlar[i]);
                            System.out.println("Tur: " + turler[i]);
                            System.out.println("Okunan: " + okunanSayfalar[i] + "/" + sayfaSayilari[i] + " sayfa");
                            System.out.println("Durum: " + durum);
                            System.out.println("Ilerleme: %" + yuzde);
                        }

                        System.out.println("--------------------------------------------");
                        System.out.println("Toplam kitap: " + kayitSayisi);
                    }
                    break;

                case "3":
                    System.out.println("\n--- KITAP ARA ---");

                    if (kayitSayisi == 0) {
                        System.out.println("Aranacak kitap kaydi yok.");
                    } else {
                        System.out.print("Aranacak kitap adi: ");
                        if (!giris.hasNextLine()) {
                            giris.close();
                            return;
                        }
                        String aranan = giris.nextLine().trim();

                        if (aranan.equals("")) {
                            System.out.println("Arama alani bos birakilamaz.");
                            break;
                        }

                        boolean bulundu = false;

                        for (int i = 0; i < kayitSayisi; i++) {
                            if (kitapAdlari[i].equals(aranan)) {
                                bulundu = true;

                                System.out.println("--------------------------------------------");
                                System.out.println("Kayit No: " + (i + 1));
                                System.out.println("Kitap: " + kitapAdlari[i]);
                                System.out.println("Yazar: " + yazarlar[i]);
                                System.out.println("Tur: " + turler[i]);
                                System.out.println("Okunan: " + okunanSayfalar[i] + "/" + sayfaSayilari[i]);

                                if (okunanSayfalar[i] == 0) {
                                    System.out.println("Durum: Okunacak");
                                } else if (okunanSayfalar[i] == sayfaSayilari[i]) {
                                    System.out.println("Durum: Okundu");
                                } else {
                                    System.out.println("Durum: Okunuyor");
                                }
                            }
                        }

                        if (!bulundu) {
                            System.out.println("Aradiginiz kitap bulunamadi.");
                        }
                    }
                    break;

                case "4":
                    System.out.println("\n--- OKUMA ILERLEMESI GUNCELLE ---");

                    if (kayitSayisi == 0) {
                        System.out.println("Guncellenecek kitap kaydi yok.");
                    } else {
                        for (int i = 0; i < kayitSayisi; i++) {
                            System.out.println((i + 1) + " - " + kitapAdlari[i] +
                                    " (" + okunanSayfalar[i] + "/" + sayfaSayilari[i] + ")");
                        }

                        System.out.print("Guncellenecek kayit numarasi: ");

                        if (!giris.hasNextLine()) {
                            giris.close();
                            return;
                        }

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

                        int indeks = kayitNo - 1;
                        System.out.print("Yeni okunan sayfa sayisi (0-" + sayfaSayilari[indeks] + "): ");

                        if (!giris.hasNextLine()) {
                            giris.close();
                            return;
                        }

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
                    }
                    break;

                case "5":
                    System.out.println("\n--- OKUMA ISTATISTIKLERI ---");

                    if (kayitSayisi == 0) {
                        System.out.println("Istatistik icin henuz kitap eklenmedi.");
                    } else {
                        int okunacakSayisi = 0;
                        int okunuyorSayisi = 0;
                        int okunduSayisi = 0;
                        int toplamOkunan = 0;
                        int tumSayfalar = 0;

                        for (int i = 0; i < kayitSayisi; i++) {
                            toplamOkunan += okunanSayfalar[i];
                            tumSayfalar += sayfaSayilari[i];

                            if (okunanSayfalar[i] == 0) {
                                okunacakSayisi++;
                            } else if (okunanSayfalar[i] == sayfaSayilari[i]) {
                                okunduSayisi++;
                            } else {
                                okunuyorSayisi++;
                            }
                        }

                        int genelYuzde = toplamOkunan * 100 / tumSayfalar;

                        System.out.println("Toplam kitap: " + kayitSayisi);
                        System.out.println("Okunacak: " + okunacakSayisi);
                        System.out.println("Okunuyor: " + okunuyorSayisi);
                        System.out.println("Okundu: " + okunduSayisi);
                        System.out.println("Toplam sayfa: " + tumSayfalar);
                        System.out.println("Okunan sayfa: " + toplamOkunan);
                        System.out.println("Genel okuma ilerlemesi: %" + genelYuzde);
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
}
