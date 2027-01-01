# Kitap Okuma Takip Programı

- **Ad Soyad:** Asrın Kuzey Akgün
- **Öğrenci No:** 2620250142
- **Ders:** Programlama Temelleri ve Algoritma - Bireysel Final Projesi

## 1. Proje Özeti ve Konu Tanımı

Bu program kitapların adını, yazarını ve okuma durumunu düzenli bir şekilde takip etmek için hazırlanmıştır. Bir kitabın kaç sayfasının okunduğu girilir ve kalan okuma ilerlemesi hesaplanır.

| Kayıt alanı | Veri tipi | Açıklama |
|---|---|---|
| Kitap adı | String | Boş bırakılamaz |
| Yazar | String | Boş bırakılamaz |
| Tür | String | Boş bırakılamaz |
| Toplam sayfa | int | 1 ile 10000 arasında |
| Okunan sayfa | int | 0 ile toplam sayfa arasında |

Arama kitap adına göre yapılır. A sürümünde isim tam olarak yazılır. B sürümünde ismin bir bölümü de aranabilir. Okunan sayfa 0 ise kitap okunacak, toplam sayfaya eşitse okundu, diğer durumlarda okunuyor olarak gösterilir.

**A ve B sürümleri:** 50 kitaplık standart Java dizisi kullanır. Kayıtlar bellekte tutulur ve program kapandığında silinir. Dosya, veritabanı ve koleksiyon kullanılmaz.


## 2. Derleme ve Çalıştırma Adımları

Java JDK kurulu bir bilgisayarda aşağıdaki komutlarla programlar açılabilir.

### IntelliJ IDEA ile açma

ZIP çıkarıldıktan sonra IntelliJ IDEA içinde File > Open ile A_Surumu veya B_Surumu klasörünü ayrı ayrı açın. Run menüsünden ilgili ana sınıfı çalıştırın. JDK seçili değilse File > Project Structure > Project SDK bölümünden kurulu JDK seçilir. Yerel IDE ayarları .gitignore ile sürüm kontrolü dışında tutulur. GitHub deposuna .idea, .iml, .class veya out dosyalarını yüklemeyin.

### A sürümü

Ana sınıf: Main (A_Surumu/src/Main.java)

```powershell
cd A_Surumu
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

### B sürümü

Ana sınıf: Main (B_Surumu/src/Main.java)

```powershell
cd B_Surumu
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

## 3. Akış Şeması (A Sürümü)

Program dizileri oluşturduktan sonra ana menüyü gösterir. Kullanıcı kitap eklemeyi seçerse önce dizinin dolu olup olmadığı kontrol edilir. Kitap bilgileri uygun olduğunda kayda geçilir. İşlem tamamlandığında menü tekrar açılır. Çıkış seçildiğinde döngü biter.

![Ana menü ve kayıt ekleme akış şeması](gorseller/akis_semasi.png)

## 4. A Sürümü - Kod Açıklaması

### Diziler ve kayıt sayısı

```java
String[] kitapAdlari = new String[50];
String[] yazarlar = new String[50];
String[] turler = new String[50];
int[] sayfaSayilari = new int[50];
int[] okunanSayfalar = new int[50];
int kayitSayisi = 0;
```

İlk kitabın adı kitapAdlari[0], yazarı yazarlar[0] ve sayfa sayısı sayfaSayilari[0] içinde durur. Her kitap aynı indeks numarasına sahip olur. kayitSayisi dolu olan elemanların sayısını tutar. Yeni kitap da bu sayının gösterdiği boş yere yazılır.

### Seçilen işlem: Kitap arama

```java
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
        System.out.println("Kayit No: " + (i + 1));
        System.out.println("Kitap: " + kitapAdlari[i]);
        System.out.println("Yazar: " + yazarlar[i]);
    }
}
if (!bulundu) {
    System.out.println("Aradiginiz kitap bulunamadi.");
}
```

- **Girdinin alınması:** Scanner ile kitabın adı alınır. trim() baştaki ve sondaki gereksiz boşlukları temizler.
- **Karar yapısı:** if, aranan adın boş olup olmadığını ve dizideki adla eşleşip eşleşmediğini kontrol eder.
- **Döngü ve dizi:** for döngüsü 0'dan kayitSayisi değerine kadar ilerler. Böylece dizinin boş kalan kısmı kontrol edilmez.
- **Çıktı:** Eşleşen kitabın sıra numarası ve bilgileri println ile yazdırılır. Hiçbir kitap eşleşmediyse bulundu değişkeni false kalır ve bulunamadı mesajı yalnızca bir kez çıkar.

Kod parçasında arama işleminin temel satırları gösterilir; tam kaynak dosyada tür ve okuma durumu da ekrana yazılır.

### Kitap ekleme ve giriş kontrolü

```java
if (kayitSayisi >= kitapAdlari.length) {
    System.out.println("Kapasite dolu! Yeni kitap eklenemez.");
    break;
}
```

50 kayıt olduğunda yeni kayıt alınmaz. Boş kitap adı, yazar veya tür girilirse ekleme yapılmaz. Sayfa sayısında hasNextInt() kullanılır. Geçerli sayı girilene kadar while döngüsü çalışır. nextInt() çağrısından sonra nextLine() satırın kalanını temizler.

Kitap bilgileri doğru olduğunda beş diziye aynı indeksle kayıt yapılır. Ardından kayitSayisi bir artırılır. Menü seçimi String olarak alınır ve switch-case ile ilgili işlem açılır. Bu nedenle menüde harf girildiğinde program kapanmaz. do-while döngüsü 0 seçilene kadar menüyü tekrar gösterir.

## 5. B Sürümü - Prompt Günlüğü

**Kullanılan araç:** ChatGPT.

İstemler, beş geliştirme aşamasının teknik çalışma talimatlarıdır. İstem metinleri ve karşılaştırmalı gerçek çıktılar sunumun ek bölümündedir.

### Prompt 1 - İlk sürüm

> Java ile kitap takip eden menülü bir konsol uygulaması yaz. Kitap adı, yazar, tür, toplam sayfa ve okunan sayfa verilerini aynı kapasitede (50) standart dizilerle sakla. ArrayList, koleksiyon, dosya ve veritabanı kullanma. Kitap ekle, listele, kitap adına göre ara, okunan sayfayı güncelle, okuma istatistiklerini göster ve çık işlemlerini yap. Scanner, karar yapıları ve döngüler kullan; boş alanları, hatalı menüyü, kapasiteyi ve sayfa sınırlarını denetle. Kaynak sınıfı KitapTakipB olsun.

**Amaç:** A ile aynı alanlara ve menüye sahip çalışan bir B sürümü oluşturmak. İlk geliştirme sırasında KitapTakipB olarak adlandırılan sınıf, son proje düzeninde Main.java dosyasına taşınmıştır.

**Sonuç ve gözlem:** İlk sürüm derlendi. Sayfa sayısı olarak " 112 " girildiğinde boşluklu sayı kabul edilmedi. Ardından girilen 2 sayısı kayıt için kullanıldı.

### Prompt 2 - Hata düzeltme

> Kitap ekleme sırasında toplam sayfa sayısı olarak başında ve sonunda boşluk bulunan " 112 " yazılınca uygulama bunu tam sayı olarak kabul etmiyor. Sayı okuma işlemini girdideki boşlukları temizleyerek düzelt. Aralık kontrollerini ve diğer menü işlemlerini koru. Aynı girdi dizisiyle önce ve sonra çalıştır.

**Amaç:** Sayının başında veya sonunda boşluk varsa geçerli sayı olarak kabul edilmesini sağlamak.

**Sonuç:** Integer.parseInt çağrısından önce trim() kullanıldı. Aynı girdilerle eski ve yeni sürüm çalıştırıldı. Eski sürüm 112'yi reddetti, düzeltilen sürüm kabul etti.

Önce (gerçek çıktıdan ilgili satırlar):

```text
Lutfen bir tam sayi giriniz.
Okunan: 0/2 sayfa
```

Sonra (gerçek çıktıdan ilgili satır):

```text
Okunan: 0/112 sayfa
```

![Düzeltmeden önce](gorseller/ekran_goruntuleri/B/prompt2_once.png)
![Düzeltmeden sonra](gorseller/ekran_goruntuleri/B/prompt2_sonra.png)

### Prompt 3 - Özellik iyileştirme

> Kitap adını ararken ismin tamamını yazmak gerekmeyecek şekilde aramayı değiştir. Büyük ve küçük harf farkı olmasın. Aynı 50 elemanlı diziyi, mevcut menüyü ve dosyasız çalışma yapısını koru. Önce ve sonra aynı arama girdisini kullanarak sonucu kontrol et.

**Amaç:** Kitabın tam adını yazmadan arama yapmak.

**Sonuç:** Aramada equals yerine contains kullanıldı. Kitap adı ve arama girdisi küçük harfe çevrildikten sonra karşılaştırılır. Önceki sürümde "prens" araması sonuç vermezken B sürümünde Küçük Prens bulundu.

Aynı "prens" arama girdisiyle önce:

```text
Aradiginiz kitap bulunamadi.
```

Sonra:

```text
Kitap: Kucuk Prens
```

![Arama öncesi](gorseller/ekran_goruntuleri/B/prompt3_once.png)
![Arama sonrası](gorseller/ekran_goruntuleri/B/prompt3_sonra.png)


### Prompt 4 - Ek işlemler

> B sürümüne onaylı kitap silme, okuma durumuna göre listeleme, yazar ve türe göre kısmi arama ekle. İstatistikte toplam kalan sayfayı göster. Kayıtlar 50 elemanlı standart dizide kalmalı. Mevcut işlemleri ve hatalı giriş kontrollerini koru. Kitap silindikten sonra dizi elemanlarını kaydır, boşalan yeri yeniden kullanılabilir yap.

**Amaç:** Kayıt silme, durum filtresi, yazar ve tür aramasını eklemek ve kalan sayfaları hesaplamak.

**Sonuç:** Yeni menü seçenekleri 6, 7 ve 8 çalıştı. 7 seçimi eski B sürümünde geçersizdi; yeni sürümde Okunuyor filtresi Küçük Prens kaydını buldu. Silmede kayıtlar sola kaydırıldı.

![Ek işlemler öncesi](gorseller/ekran_goruntuleri/B/prompt4_once.png)
![Ek işlemler sonrası](gorseller/ekran_goruntuleri/B/prompt4_sonra.png)

### Prompt 5 - Sıralama

> Ayrıntılı arama menüsüne iki listeleme seçeneği ekle: kitap adına göre A-Z sıralama ve kalan sayfa sayısına göre küçükten büyüğe sıralama. Standart int[] indeks dizisi ve iç içe for döngüleriyle çalış. Kitapların asıl kayıt numaralarını değiştirme. Aynı girdilerle iki sıralamayı ve normal listeyi kontrol et.

**Amaç:** Kitapları farklı ölçütlerle sıralamak, kayıt numaralarını korumak.

**Sonuç:** Ad sıralamasında 1984, Dune, Küçük Prens; kalan sayfaya göre 1984 (0), Küçük Prens (70), Dune (400) sırası elde edildi. Normal listeye dönünce ilk ekleme sırası korundu.

![Sıralama öncesi](gorseller/ekran_goruntuleri/B/prompt5_once.png)
![Sıralama sonrası](gorseller/ekran_goruntuleri/B/prompt5_sonra.png)

## 6. Test Tablosu ve Karşılaştırma

A ve B uygulamaları boş dizilerle başlatıldı. Aynı test girdileri aynı sırayla verildi. Her iki sürüm 50 kayıt kapasitesinde çalıştı. Aşağıdaki sonuçlar çalıştırılan programların çıktılarıdır.

| # | Test senaryosu | Beklenen sonuç | A | B |
|---|---|---|---|---|
| 1 | Kayıt eklemeden listele | Kayıt yok mesajı | Geçti, mesaj çıktı | Geçti, mesaj çıktı |
| 2 | Ad ve yazar alanlarını boş bırak | Uyarı ve kayıt yok | Geçti, eklemedi | Geçti, eklemedi |
| 3 | Kitap ekle ve listele | Kitap listede | Geçti, 42/112 | Geçti, 42/112 |
| 4 | Küçük Prens ve Dune ara | İlkinde kitap, ikincisinde sonuç yok | Geçti | Geçti |
| 5 | 9 ve abc gir | Uyarı ve menü | Geçti, iki uyarı | Geçti, iki uyarı |
| 6 | 50 kayıt ekle, 51. kaydı dene | Kapasite uyarısı | Geçti, 50/50 | Geçti, 50/50 |
| 7 | Listeden dön ve 0 seç | Ana menü ve çıkış | Geçti | Geçti |
| 8 | Hatalı sayfa verileri gir | Tekrar doğru sayı ister | Geçti | Geçti |
| 9 | Okunan sayfayı 112 yap | %100, 1 kitap okundu | Geçti | Geçti |
| 10 | Hatalı kayıt no ve sayfa gir | Uyarı, eski kayıt korunur | Geçti, 42/112 | Geçti, 42/112 |

### B sürümünün ek testleri

| Test | Beklenen sonuç | Sonuç |
|---|---|---|
| 11 | Kitap silme, sıra ve kapasite kontrolü | Geçti |
| 12 | Üç okuma durumu filtresi ve hatalı seçim | Geçti |
| 13 | Yazar ve tür araması, sonuç yok | Geçti |
| 14 | Silmeyi iptal etme, hatalı numara, kalan sayfa | Geçti |
| 15 | Boş dizide ek işlemler | Geçti |
| 16 | 50 kayıt doluyken silme ve yeni kitap ekleme | Geçti |
| 17 | İki sıralama biçimi ve kayıt numaralarının korunması | Geçti |

A 10/10, B 17/17 testten geçti. 35 çalışma kaydının girdileri ve gerçek Java çıktıları [Test_Kayitlari.txt](sunum/test_kayitlari/Test_Kayitlari.txt) dosyasındadır (27 son sürüm testi ve 8 önce/sonra kaydı). Çıktı görselleri sunumun ek bölümündedir. Görseller gerçek Java çıktılarının düz metin görünümünü veya gerçek çıktı satırlarının görsel aktarımını içerir; IntelliJ ekran görüntüsü değildir.

![A kitap ekleme ve listeleme](gorseller/ekran_goruntuleri/A/03_ekleme_liste.png)
![B kitap ekleme ve listeleme](gorseller/ekran_goruntuleri/B/03_ekleme_liste.png)

### Somut farklar ve değerlendirme

| Özellik | A sürümü | B sürümü |
|---|---|---|
| Dizi | Beş paralel dizi | Kitap[] nesne dizisi |
| Kod düzeni | İşlemler main içinde | İşlemler ayrı metotlarda |
| Sayı kontrolü | Scanner.hasNextInt | Integer.parseInt ve try-catch |
| Arama | Tam ad eşleşmesi | Kısmi ve harfe duyarsız eşleşme |
| Kapasite | 50 | 50 |
| Kayıt | Bellekte | Bellekte |
| Silme | Yok | Onaylı silme, dizi kaydırma |
| Filtre | Yok | Okuma durumuna göre |
| Ek arama | Yok | Yazar ve tür |
| Sıralama | Yok | A-Z ve kalan sayfa |
| Kalan sayfa | Yok | Toplam ve sıralı liste |

Temel Java yapılarını açıklamak için A daha anlaşılır bir örnektir. Her işlem aynı main metodunda görülebilir ve dizi indekslerinin takibi kolaydır. B, işlemlerin metotlara ayrılması, silme, durum filtresi, arama ve sıralama sayesinde daha kapsamlıdır. Kitabın tam adını yazmadan arama yapması da kullanım açısından daha pratiktir.

### Başvurulan kaynaklar

- Ders notu: Java Ders Notu - Karar Yapıları, Döngüler ve Diziler (40 Örnek).
- Proje Yönergesi ve Öğrenci README Şablonu.
- Java dil temelleri: https://dev.java/learn/language-basics/
- Java karar yapıları ve döngüler: https://dev.java/learn/language-basics/controlling-flow/
