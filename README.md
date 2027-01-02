# Kitap Okuma Takip Programı

**Ad Soyad:** Asrın Kuzey Akgün  
**Öğrenci No:** 2620250142  
**Ders:** Programlama Temelleri ve Algoritma

## 1. Proje Özeti ve Konu Tanımı

Bu program Java ile yazılmış bir kitap takip uygulamasıdır. Konsoldaki menüden kitap eklenir, listelenir ve adına göre aranır. Bir kitabın kaç sayfasının okunduğu da güncellenebilir.

### Kayıt alanları

| Alan | Veri tipi | Girdi koşulu |
|---|---|---|
| Kitap adı | String | Boş olamaz |
| Yazar | String | Boş olamaz |
| Tür | String | Boş olamaz |
| Toplam sayfa | int | 1–10000 |
| Okunan sayfa | int | 0 ile toplam sayfa arasında |

Okuma durumu, okunan sayfa sayısından hesaplanır:

- 0 sayfa: Okunacak
- Toplam sayfadan az ve 0'dan fazla: Okunuyor
- Toplam sayfaya eşit: Okundu

Örneğin 112 sayfalık kitabın 42 sayfası okunmuşsa durum Okunuyor olur. Tam sayı bölmesiyle hesaplanan ilerleme %37'dir.

### Kapasite ve arama

A ve B sürümünde en fazla 50 kitap tutulabilir. Bilgiler Java dizilerinde saklanır ve program kapanınca silinir. Dosya, veritabanı veya koleksiyon kullanılmaz.

A sürümü kitap adını tam olarak karşılaştırır. B sürümü, kitap adının bir bölümünü de arar ve büyük/küçük harf farkını dikkate almaz.

### Ana menü

| Seçim | İşlem | Sürüm |
|---|---|---|
| 1 | Kitap ekle | A ve B |
| 2 | Kitapları listele | A ve B |
| 3 | Kitap adına göre ara | A ve B |
| 4 | Okunan sayfayı güncelle | A ve B |
| 5 | Okuma istatistikleri | B |
| 6 | Kitap sil | B |
| 7 | Okuma durumuna göre listele | B |
| 8 | Yazar/tür araması ve sıralama | B |
| 0 | Çıkış | A ve B |

## 2. Derleme ve Çalıştırma Adımları

Java JDK kurulu olmalıdır. Programlar ayrı ayrı çalıştırılır, çünkü iki sürümün de ana sınıfı Main'dir.

### A sürümü

Kaynak dosya: [A_Surumu/src/Main.java](A_Surumu/src/Main.java)

Proje ana klasöründe terminal açın:

```powershell
cd A_Surumu
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

### B sürümü

Kaynak dosya: [B_Surumu/src/Main.java](B_Surumu/src/Main.java)

Proje ana klasöründe yeni bir terminal açın:

```powershell
cd B_Surumu
javac -encoding UTF-8 -d out src/Main.java
java -cp out Main
```

### IntelliJ IDEA veya VS Code ile çalışma

- IntelliJ IDEA: Windows'ta ilgili sürümün IntelliJ_ile_Ac.bat dosyasını açın. Elle açmak için File > Open ile A_Surumu veya B_Surumu klasörünü seçin. src/Main.java içindeki main metodunu Run ile çalıştırın. Gerekirse Project Structure bölümünden kurulu JDK'yı seçin ve src klasörünü Sources Root olarak işaretleyin.
- VS Code: Extension Pack for Java eklentisini kurun. File > Open Folder ile A_Surumu veya B_Surumu klasörünü açın. src/Main.java dosyasındaki main metodunun üzerindeki Run seçeneğini kullanın. Terminal zaten sürüm klasöründeyse yukarıdaki cd komutunu atlayın.

GitHub'a .idea, .iml, .class, out ve bin gibi geçici IDE ve derleme dosyaları yüklenmez.

## 3. Akış Şeması (A Sürümü)

![Ana menü ve kitap ekleme akışı](gorseller/akis_semasi.png)

1. Beş dizi oluşturulur ve kayıt sayısı 0 olarak başlatılır.
2. Ana menü gösterilir ve kullanıcının seçimi alınır.
3. Kitap ekleme seçilirse önce kapasite kontrol edilir. Doluysa menüye dönülür.
4. Boş alanlar ve geçersiz sayfa değerleri kontrol edilir. Geçerli bilgiler dizilerde ilk boş sıraya eklenir.
5. Kayıt sayısı artırılır. İşlemden sonra ana menü yeniden gösterilir.
6. Kullanıcı 0 seçtiğinde program kapanır.

## 4. A Sürümü - Kod Açıklaması

**Yönerge:** A sürümünü öğrenci yapay zekâ yardımı olmadan kendi başına yazmalıdır. Buradaki A kodu bir öğrenme örneğidir, bağımsız öğrenci çalışması değildir.

A sürümü 210 satır. Kitap ekleme, listeleme, arama, güncelleme ve çıkış main metodundadır. Sayfa sayısını kontrol eden ayrı metodun adı sayfaOku. Menüde switch-case, koşullarda if-else kullanılır. Listeleme ile arama için aynı for döngüsü çalışır.

### Diziler ve kayıt sayısı

```java
String[] kitapAdlari = new String[50];
String[] yazarlar = new String[50];
String[] turler = new String[50];
int[] sayfaSayilari = new int[50];
int[] okunanSayfalar = new int[50];

int kayitSayisi = 0;
```

Bir kitabın bütün bilgileri aynı indeks numarasında tutulur. İlk kitabın adı kitapAdlari[0], yazarı yazarlar[0], toplam sayfası sayfaSayilari[0] ve okunan sayfası okunanSayfalar[0] dizisindedir. Örneğin kayıt sayısı 3 olduğunda dizinin 0, 1 ve 2 numaralı yerleri doludur; yeni kitap 3. indekse yazılır.

### Kitap ekleme ve girdi kontrolü

```java
if (kayitSayisi >= kitapAdlari.length) {
    System.out.println("Kapasite dolu! Yeni kitap eklenemez.");
    break;
}
```

Bu koşul, 50 kitap sınırına ulaşıldığında yeni kayıt alınmasını engeller. Kitap adı, yazar ve tür bir for döngüsünde sırayla alınır; herhangi biri boşsa kayıt iptal edilir. Sayfa bilgileri sayfaOku metodunda hasNextInt() ile kontrol edilir. Sayfa sayısı izin verilen aralıkta değilse while döngüsü yeni bir değer ister. nextInt() sonrasında nextLine() çağrılarak satırın kalan kısmı temizlenir.

```java
kitapAdlari[kayitSayisi] = bilgiler[0];
yazarlar[kayitSayisi] = bilgiler[1];
turler[kayitSayisi] = bilgiler[2];
sayfaSayilari[kayitSayisi] = toplamSayfa;
okunanSayfalar[kayitSayisi] = okunan;
kayitSayisi++;
```

Bilgiler doğruysa kitap dizilere eklenir. kayitSayisi bir artar. Hatalı bilgiler kaydedilmez.

### Seçilen işlem: Kitap adına göre arama

Listeleme (2) ve arama (3) aynı döngüyü kullanır. Arama seçildiğinde girilen ad boş olamaz. Döngüde aranan ada eşit olmayan kayıtlar continue ile atlanır.

```java
boolean bulundu = false;
for (int i = 0; i < kayitSayisi; i++) {
    if (arama && !kitapAdlari[i].equals(aranan))
        continue;
    bulundu = true;
    System.out.println(cizgi);
    System.out.println("Kayit No: " + (i + 1));
    System.out.println("Kitap: " + kitapAdlari[i]);
    // Diğer kayıt alanları da yazdırılır.
}
```

| Kod bölümü | Görevi |
|---|---|
| arama | 3 seçilmişse true, listeleme seçilmişse false olur. |
| aranan.equals("") | Boş aramayı engeller. |
| for (int i = 0; i < kayitSayisi; i++) | Yalnızca dolu kayıtları gezer. |
| arama && !kitapAdlari[i].equals(aranan) | Aramada eşleşmeyen kaydı continue ile atlar. |
| bulundu = true | En az bir kayıt gösterildiğini belirtir. |
| if (!bulundu) | Döngü sonunda eşleşme yoksa uyarı verir. |

### Dizi, döngü ve karar yapılarının kullanımı

- Dizi: Beş ayrı 50 elemanlı dizi, kitap bilgilerini saklar.
- do-while: Çıkış seçilene kadar ana menüyü tekrar gösterir.
- while: Kitap eklerken toplam ve okunan sayfa değerleri geçerli olana kadar yeniden giriş ister.
- for: Metin alanlarını kontrol eder, kitapları listeler, arar ve güncelleme için kayıtları gösterir.
- if, else if, else: Boş listeyi, kapasiteyi, arama eşleşmesini, geçersiz verileri ve üç okuma durumunu kontrol eder.
- switch-case: Menüdeki numaraya göre işlemi seçer. default bölümü hatalı menü girişlerini karşılar.

### Listeleme, arama ve güncelleme

Listelemede dolu kayıtlar sırayla yazılır. Aramada yalnızca adı tam eşleşen kayıtlar yazdırılır. Okuma durumu, okunan sayfa sayısından belirlenir. Güncelleme sırasında kayıt numarasından 1 çıkarılarak dizinin indeksi bulunur ve sayfa değeri doğrulanır. Toplu istatistik işlemi B sürümüne özeldir.

## 5. B Sürümü - Prompt Günlüğü

**Kullanılan yapay zekâ aracı:** ChatGPT.

B sürümünde de aynı kitap bilgileri ve 50 kitap sınırı var. Aşağıda geliştirme sırasında kullanılan promptlar ve her değişiklikten sonraki test sonuçları yer alıyor. Önce ve sonra aynı girdiler kullanıldı.

### Prompt 1 - İlk sürüm

> Java ile kitap takip eden menülü bir konsol uygulaması yaz. Kitap adı, yazar, tür, toplam sayfa ve okunan sayfa verilerini aynı kapasitede (50) standart dizilerle sakla. ArrayList, koleksiyon, dosya ve veritabanı kullanma. Kitap ekle, listele, kitap adına göre ara, okunan sayfayı güncelle, okuma istatistiklerini göster ve çık işlemlerini yap. Scanner, karar yapıları ve döngüler kullan; boş alanları, hatalı menüyü, kapasiteyi ve sayfa sınırlarını denetle. Kaynak sınıfı KitapTakipB olsun.

**Amaç:** Dizilerle çalışan ilk B sürümünü hazırlamak.

**Sonuç:** Program derlendi ve menü açıldı. Ancak toplam sayfa alanına " 112 " yazıldığında sayı kabul edilmedi. Bir sonraki giriş olan 2, toplam sayfa olarak kaydedildi. İkinci prompt bu hatayla ilgili. İlk sürümde sınıfın adı KitapTakipB idi, son sürümde Main oldu.

### Prompt 2 - Hata düzeltme

> Kitap ekleme sırasında toplam sayfa sayısı olarak başında ve sonunda boşluk bulunan " 112 " yazılınca uygulama bunu tam sayı olarak kabul etmiyor. Sayı okuma işlemini girdideki boşlukları temizleyerek düzelt. Aralık kontrollerini ve diğer menü işlemlerini koru. Aynı girdi dizisiyle önce ve sonra çalıştır.

**Amaç:** Sayının başında ve sonunda boşluk olsa da sayıyı okuyabilmek.

**Sonuç:** Integer.parseInt çağrısından önce trim() kullanıldı. Aynı girdiyle önceki sürüm 2 sayfa, sonraki sürüm 112 sayfa kaydetti.

| Girdi | Önce | Sonra |
|---|---|---|
| " 112 " | Tam sayı uyarısı; okunan 0/2 | Okunan 0/112 |

![Hata düzeltme öncesi](gorseller/ekran_goruntuleri/B/prompt2_once.png)
![Hata düzeltme sonrası](gorseller/ekran_goruntuleri/B/prompt2_sonra.png)

### Prompt 3 - Özellik iyileştirme

> Kitap adını ararken ismin tamamını yazmak gerekmeyecek şekilde aramayı değiştir. Büyük ve küçük harf farkı olmasın. Aynı 50 elemanlı diziyi, mevcut menüyü ve dosyasız çalışma yapısını koru. Önce ve sonra aynı arama girdisini kullanarak sonucu kontrol et.

**Amaç:** Kitap adının tamamını yazmadan arama yapabilmek.

**Sonuç:** Kitap adı ve aranan kelime küçük harfe çevrilir. Tam eşleşme yerine contains ile kelimenin kitap adında geçip geçmediğine bakılır.

| Girdi | Önce | Sonra |
|---|---|---|
| prens | Aradiginiz kitap bulunamadi. | Kitap: Kucuk Prens |

![Kısmi arama öncesi](gorseller/ekran_goruntuleri/B/prompt3_once.png)
![Kısmi arama sonrası](gorseller/ekran_goruntuleri/B/prompt3_sonra.png)

### Prompt 4 - Ek işlemler

> B sürümüne onaylı kitap silme, okuma durumuna göre listeleme, yazar ve türe göre kısmi arama ekle. İstatistikte toplam kalan sayfayı göster. Kayıtlar 50 elemanlı standart dizide kalmalı. Mevcut işlemleri ve hatalı giriş kontrollerini koru. Kitap silindikten sonra dizi elemanlarını kaydır, boşalan yeri yeniden kullanılabilir yap.

**Amaç:** Silme, okuma durumu filtresi, yazar/tür araması ve kalan sayfa istatistiği eklemek.

**Sonuç:** Menüye 6, 7 ve 8 numaralı seçenekler eklendi. Kitap silinince sonraki kayıtlar bir sıra sola kayar. Boşalan yere yeni kitap eklenebilir.

| Girdi | Önce | Sonra |
|---|---|---|
| 7, ardından 2 (Okunuyor) | Geçersiz menü seçimi | Kucuk Prens bulundu; bulunan kitap: 1 |

![Durum filtresi öncesi](gorseller/ekran_goruntuleri/B/prompt4_once.png)
![Durum filtresi sonrası](gorseller/ekran_goruntuleri/B/prompt4_sonra.png)

### Prompt 5 - Sıralama

> Ayrıntılı arama menüsüne iki listeleme seçeneği ekle: kitap adına göre A-Z sıralama ve kalan sayfa sayısına göre küçükten büyüğe sıralama. Standart int[] indeks dizisi ve iç içe for döngüleriyle çalış. Kitapların asıl kayıt numaralarını değiştirme. Aynı girdilerle iki sıralamayı ve normal listeyi kontrol et.

**Amaç:** Kayıt numaralarını değiştirmeden kitap adına veya kalan sayfa sayısına göre sıralamak.

**Sonuç:** Sıralama için ayrı bir int[] dizisi ve iç içe for döngüleri kullanılır. Normal listedeki kayıt numaraları ve sıra değişmez.

| Girdi | Önce | Sonra |
|---|---|---|
| 8, ardından 3 (A-Z) | Geçersiz arama alanı | 1984, Dune, Kucuk Prens |

Kalan sayfa sıralaması: 1984 (0), Kucuk Prens (70), Dune (400).

![A-Z sıralama öncesi](gorseller/ekran_goruntuleri/B/prompt5_once.png)
![A-Z sıralama sonrası](gorseller/ekran_goruntuleri/B/prompt5_sonra.png)

## 6. Test Tablosu ve Karşılaştırma

### Ortak testler

Her testte program boş listeyle başlatıldı. 1–8 ve 10. testlerde A ve B için aynı girdiler kullanıldı. İlk 7 test yönergede zorunlu. 9. testte iki sürümde de okunan sayfa güncellendi ve listeye bakıldı. B sürümünde ayrıca istatistikler açıldı.

| No | Test senaryosu | Beklenen sonuç | A sürümü | B sürümü |
|---|---|---|---|---|
| 1 | Kayıt eklemeden listele | Boş liste mesajı | Geçti | Geçti |
| 2 | Kitap adı ve yazar alanını boş bırak | Kayıt eklenmez | Geçti, 0/50 | Geçti, 0/50 |
| 3 | Kucuk Prens ekle ve listele | Kitap listede görünür | Geçti, 42/112 | Geçti, 42/112 |
| 4 | Kucuk Prens ve Dune adlarını ara | İlkinde kayıt, ikincisinde uyarı | Geçti | Geçti |
| 5 | Menüye 9 ve abc yaz | Uyarı, menüye dönüş | Geçti | Geçti |
| 6 | 50 kitap ekle ve 51. kitabı dene | Kapasite uyarısı | Geçti, 50/50 | Geçti, 50/50 |
| 7 | Listeleme sonrası 0 seç | Menüye dönüp program kapanır | Geçti | Geçti |
| 8 | Hatalı toplam ve okunan sayfa gir | Geçerli değer yeniden istenir | Geçti | Geçti |
| 9 | Okunan sayfayı 112 yap | Listede %100, B istatistikte 1 kitap okundu | Geçti, %100 | Geçti, %100 |
| 10 | Hatalı kayıt numarası ve sayfa gir | Önceki kayıt korunur | Geçti, 42/112 | Geçti, 42/112 |

### B sürümünün ek testleri

| No | Test | Sonuç |
|---|---|---|
| 11 | Kitap silme ve yeniden ekleme | Geçti; silinen kitabın yeri yeniden kullanılabildi. |
| 12 | Üç okuma durumu filtresi | Geçti; her durum için bir kayıt bulundu. Hatalı seçim reddedildi. |
| 13 | Yazar ve tür araması | Geçti; yazar aramasında 1, Roman türünde 2 kayıt bulundu. Sonuç yoksa uyarı verildi. |
| 14 | Silme iptali, hatalı numara ve kalan sayfa | Geçti; silme iptal edildi. Kalan sayfa 470 olarak hesaplandı. |
| 15 | Boş dizide ek işlemler | Geçti; silme, filtre ve arama için kayıt yok mesajları gösterildi. |
| 16 | Dolu dizide silme ve ekleme | Geçti; 50 kayıt doluyken silme yapıldı, boşalan yere yeni kitap eklendi. |
| 17 | A-Z ve kalan sayfa sıralaması | Geçti; iki sıralama çalıştı, normal kayıt sırası korundu. |

**Test sonucu:** A öğrenme örneğinde 10 testin 10’u, B sürümünde 17 testin 17’si geçti. Toplam 27 test tekrar çalıştırıldı. A yeni menüsüyle beklenen sonuçları verdi. B’nin çıktıları önceki testlerle aynı kaldı.

[35 çalışma kaydının girdileri ve konsol çıktıları](sunum/test_kayitlari/Test_Kayitlari.txt) (27 son sürüm testi ve 8 B önce/sonra kaydı) ve [proje sunumu](sunum/KitapTakip_Sunum.pptx) ek bilgilerdir.

**A sürümü - kitap ekleme ve listeleme**

![A kitap ekleme ve listeleme](gorseller/ekran_goruntuleri/A/03_ekleme_liste.png)

**B sürümü - kitap ekleme ve listeleme**

![B kitap ekleme ve listeleme](gorseller/ekran_goruntuleri/B/03_ekleme_liste.png)

### A ve B arasındaki somut farklar

| Özellik | A sürümü | B sürümü |
|---|---|---|
| Dizi yapısı | Beş paralel dizi | Kitap[] nesne dizisi |
| Kod düzeni | Menü main içinde, sayfa doğrulama ayrı metotta | İşlemler ayrı metotlarda |
| Sayı kontrolü | Scanner.hasNextInt | Integer.parseInt, trim ve try-catch |
| Kitap adı araması | Tam eşleşme | Kısmi ve harf duyarsız |
| Kapasite | 50 | 50 |
| Kayıt saklama | Bellekte | Bellekte |
| Okuma ilerlemesi güncelleme | Var | Var |
| Okuma istatistikleri | Yok | Var |
| Silme | Yok | Onaylı silme |
| Okuma durumuna göre filtre | Yok | Var |
| Yazar ve tür araması | Yok | Var |
| Sıralama | Yok | A-Z ve kalan sayfa |
| Kalan sayfa toplamı | Yok | Var |

### Değerlendirme

A sürümünde her kitap için beş ayrı dizinin aynı sırası kullanılır. Menü main metodunda olduğu için ekleme, listeleme ve arama işlemlerini takip etmek daha kolaydır. B sürümünde ise bir kitabın bütün bilgileri Kitap nesnesinde tutulur. İşlemler ayrı metotlardadır. B, silme, filtreleme, sıralama ve istatistik özellikleriyle A’dan daha fazla işlem yapabilir.

## Kaynaklar

- Ders notu: Java Ders Notu - Karar Yapıları, Döngüler ve Diziler (40 Örnek).
- Proje Yönergesi ve Öğrenci README Şablonu.
- Java dil temelleri: https://dev.java/learn/language-basics/
- Java karar yapıları ve döngüler: https://dev.java/learn/language-basics/controlling-flow/
