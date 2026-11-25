# Adim Sozlugu (Cucumber)

Bu dosya, `.feature` dosyalarindaki KISA is adimlarinin AYRINTILI karsiliklarini anlatir. Gauge'daki `.cpt` (concept) dosyalarinin Cucumber karsiligidir.
Cucumber'da bu ayrinti adim kodunun icindedir (`CucumberSteps.java`); bu dosya ayni ayrintiyi insan diliyle anlatir. Her satir Java'da gercekten calisan bir islemdir.

`W` = yapilan islem, `T` = dogrulama.

## Ortak adimlar

### Kullanici ana sayfayi acar

Tarayici acilir ve test sitesinin ana sayfasi yuklenir. Hemen her senaryonun ilk adimidir.

**Kullanildigi senaryolar:** 15 case'te kullanilir (ornek: AUTH-001, AUTH-002, AUTH-013, AUTH-014, AUTH-015, AUTH-016 ve digerleri)

**Sirayla yapilanlar:**

1. `T` Ana sayfanin acildigi ve logonun gorundugu dogrulanir

### Kullanici Signup Login sayfasini acar

Ustteki menuden giris ve kayit sayfasi acilir. Sayfada solda giris (Login to your account), sagda yeni kayit (New User Signup!) bolumu bulunur.

**Kullanildigi senaryolar:** AUTH-001, AUTH-002, AUTH-013, AUTH-014, AUTH-015, AUTH-016, AUTH-017, AUTH-018, AUTH-019

**Sirayla yapilanlar:**

1. `W` Ustteki menuden Signup Login sayfasi acilir
2. `T` Login sayfasinda giris formunun gorundugu dogrulanir

## Kayit, giris ve cikis adimlari

### Yeni bir kullanici kaydedilir

Sifirdan yeni bir kullanici olusturulur: Signup, hesap bilgileri formu, hesabi olusturma ve ana sayfaya donus. Sonunda kullanici giris yapmis halde ana sayfadadir. Bircok senaryonun hazirlik adimidir. Test bitince hesap otomatik silinir.

**Kullanildigi senaryolar:** AUTH-002, AUTH-013, AUTH-014, AUTH-019

**Sirayla yapilanlar:**

1. (alt adim) Kullanici ana sayfayi acar
2. (alt adim) Kullanici Signup Login sayfasini acar
3. `W` Yeni kayit bolumune "benzersiz bir ad" adi ve "benzersiz bir e-posta" e-postasi yazilip Signup butonuna basilir
4. `W` Hesap bilgileri formu gecerli degerlerle doldurulup Create Account butonuna basilir
5. `T` Hesap olusturuldu sayfasinda "Account Created!" basliginin gorundugu dogrulanir
6. `W` Continue butonuna basilir
7. `T` Menude giris yapan kullanicinin adinin gorundugu dogrulanir

### Sistemde kayitli bir kullanici vardir ve giris yapmistir

Senaryonun baslangic durumu: sistemde kayitli bir kullanici var ve oturumu acik.

**Kullanildigi senaryolar:** AUTH-019

**Sirayla yapilanlar:**

1. (alt adim) Yeni bir kullanici kaydedilir

### Sistemde kayitli bir kullanici vardir ve oturum kapalidir

Senaryonun baslangic durumu: sistemde kayitli bir kullanici var ama oturumu kapali. Once kullanici kaydedilir, sonra cikis yapilir.

**Kullanildigi senaryolar:** AUTH-002, AUTH-013, AUTH-014

**Sirayla yapilanlar:**

1. (alt adim) Yeni bir kullanici kaydedilir
2. `W` Menuden Logout baglantisina basilarak oturum kapatilir
3. `T` Menude Signup Login baglantisinin gorundugu dogrulanir

### Kullanici <ad> adi ve <eposta> e-postasi ile kayit formunu baslatir

Giris sayfasinin sag tarafindaki yeni kayit bolumune ad ve e-posta yazilir ve Signup butonuna basilir.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `W` Yeni kayit bolumune "<ad>" adi ve "<eposta>" e-postasi yazilip Signup butonuna basilir

### Hesap bilgileri formu doldurulup hesap olusturulur

Hesap bilgileri formundaki butun zorunlu alanlar gecerli degerlerle doldurulur ve Create Account butonuna basilir.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `W` Hesap bilgileri formu gecerli degerlerle doldurulup Create Account butonuna basilir

### Hesap olusturuldu mesaji gorunur

Hesap basariyla olusunca "ACCOUNT CREATED!" sayfasi gorunur.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `T` Hesap olusturuldu sayfasinda "Account Created!" basliginin gorundugu dogrulanir

### Kullanici Continue butonuna basar

Hesap olusturuldu sayfasindan ana sayfaya donulur ve kullanici giris yapmis olur.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `W` Continue butonuna basilir

### Menude giris yapan kullanicinin adi gorunur

Giris yapmis kullanicinin adi ustteki menude "Logged in as" yazisiyla birlikte gosterilir ve kayit sirasinda girilen adla ayni olmalidir.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `T` Menude giris yapan kullanicinin adinin gorundugu dogrulanir

### Kullanici hesabini siler

Test hesabi menudeki "Delete Account" baglantisiyla silinir (sitede cop veri birakmamak icin).

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `W` Menuden hesap silinir

### Hesap silindi mesaji gorunur

Hesap silinince "ACCOUNT DELETED!" sayfasi gorunur.

**Kullanildigi senaryolar:** AUTH-001

**Sirayla yapilanlar:**

1. `T` Hesap silindi sayfasinda "Account Deleted!" basliginin gorundugu dogrulanir

### Kullanici kayitli kullanicinin adi ve e-postasi ile tekrar kayit olmayi dener

Daha once kayit olmus kullanicinin adi ve e-postasi, yeni kayit bolumune yazilir ve Signup butonuna basilir.

**Kullanildigi senaryolar:** AUTH-002

**Sirayla yapilanlar:**

1. `W` Kayitli kullanicinin adi ve e-postasi yeni kayit bolumune yazilip Signup butonuna basilir

### Kayit reddedilir ve <mesaj> hata mesaji gorunur

Kayit reddedilir: hesap bilgileri formu acilmaz, sayfada hata mesaji gorunur ve kullanici giris sayfasinda kalir.

**Kullanildigi senaryolar:** AUTH-002

**Sirayla yapilanlar:**

1. `T` Kayit sayfasinda "<mesaj>" hata mesajinin gorundugu dogrulanir
2. `T` Login sayfasinda giris formunun gorundugu dogrulanir

### Kullanici kayitli e-posta ve sifresiyle giris yapar

Kayitli kullanici, kayit olurken kullandigi e-posta ve sifreyle giris yapar.

**Kullanildigi senaryolar:** AUTH-013

**Sirayla yapilanlar:**

1. (alt adim) Kullanici Signup Login sayfasini acar
2. `W` Giris formuna kayitli e-posta ve sifre yazilip Login butonuna basilir

### Kullanici kayitli e-posta ve <sifre> sifresiyle giris yapar

Kayitli e-posta ile, ama kayitli olmayan bir sifreyle giris denenir.

**Kullanildigi senaryolar:** AUTH-014

**Sirayla yapilanlar:**

1. (alt adim) Kullanici Signup Login sayfasini acar
2. `W` Giris formuna kayitli e-posta ve "<sifre>" sifresi yazilip Login butonuna basilir

### Kullanici kayitsiz bir e-posta ve <sifre> sifresiyle giris yapar

Sistemde kayitli olmayan bir e-posta ve verilen sifreyle giris denenir.

**Kullanildigi senaryolar:** AUTH-015

**Sirayla yapilanlar:**

1. (alt adim) Kullanici Signup Login sayfasini acar
2. `W` Giris formuna kayitsiz bir e-posta ve "<sifre>" sifresi yazilip Login butonuna basilir

### Kullanici ana sayfada giris yapmis olarak gorunur

Basarili giristen sonra menude kullanicinin adi ve Logout baglantisi gorunur.

**Kullanildigi senaryolar:** AUTH-013

**Sirayla yapilanlar:**

1. `T` Menude giris yapan kullanicinin adinin gorundugu dogrulanir
2. `T` Menude Logout baglantisinin gorundugu dogrulanir

### Giris reddedilir ve <mesaj> hata mesaji gorunur

Giris basarisiz olur: hata mesaji gosterilir ve oturum acilmaz.

**Kullanildigi senaryolar:** AUTH-014, AUTH-015

**Sirayla yapilanlar:**

1. `T` Giris hata mesajinin "<mesaj>" oldugu dogrulanir
2. `T` Sayfanin login adresinde kaldigi dogrulanir
3. `T` Kullanicinin giris yapmamis oldugu dogrulanir

### Giris hata mesaji henuz gorunmez

Giris denenmeden once ekranda hata mesaji olmadigi kontrol edilir ("once yoktu, sonra cikti" kaniti).

**Kullanildigi senaryolar:** AUTH-015

**Sirayla yapilanlar:**

1. `T` Giris hata mesajinin gorunmedigi dogrulanir

### Kullanici giris formunu <eposta> e-postasi ve <sifre> sifresiyle gondermeyi dener

Giris formu verilen degerlerle doldurulup gonderilir. Deger "(bos)" ise o alan bos birakilir. Giris sayfasi onceden acik olmalidir.

**Kullanildigi senaryolar:** AUTH-016, AUTH-017, AUTH-018

**Sirayla yapilanlar:**

1. `W` Giris formuna "<eposta>" e-postasi ve "<sifre>" sifresi yazilip Login butonuna basilir; bos verilen alan bos birakilir

### Giris formu gonderilmez ve e-posta alani <eposta_eksik> sifre alani <sifre_eksik> olarak isaretlenir

Bos alan nedeniyle tarayici formu gondermez: bos birakilan alan zorunlu alan uyarisi verir, sayfa degismez ve sunucudan hata mesaji gelmez. Durumlar evet ya da hayir olarak verilir.

**Kullanildigi senaryolar:** AUTH-016, AUTH-017, AUTH-018

**Sirayla yapilanlar:**

1. `T` E-posta alaninin zorunlu alan uyarisi verme durumunun "<eposta_eksik>" oldugu dogrulanir
2. `T` Sifre alaninin zorunlu alan uyarisi verme durumunun "<sifre_eksik>" oldugu dogrulanir
3. `T` Sayfanin login adresinde kaldigi dogrulanir
4. `T` Giris hata mesajinin gorunmedigi dogrulanir

### Kullanici oturumu kapatir

Giris yapmis kullanici menuden cikis yapar ve giris sayfasina doner.

**Kullanildigi senaryolar:** AUTH-019

**Sirayla yapilanlar:**

1. `W` Menuden Logout baglantisina basilarak oturum kapatilir
2. `T` Login sayfasinda giris formunun gorundugu dogrulanir

### Cikis sonrasi giris izi kalmaz

Cikis yapildiktan sonra menude giris izi kalmadigi, ana sayfaya gidilince de oturumun kapali oldugu kontrol edilir.

**Kullanildigi senaryolar:** AUTH-019

**Sirayla yapilanlar:**

1. `T` Menude Signup Login baglantisinin gorundugu dogrulanir
2. `T` Menude Logged in as yazisinin gorunmedigi dogrulanir
3. `W` Ana sayfaya gidilir
4. `T` Menude Signup Login baglantisinin gorundugu dogrulanir
5. `T` Kullanicinin giris yapmamis oldugu dogrulanir

## Urun ve arama adimlari

### Kullanici Products sayfasini acar

Ustteki menuden urunler sayfasi acilir ve "ALL PRODUCTS" basliginin gorundugu kontrol edilir.

**Kullanildigi senaryolar:** CART-001, CHK-002, PROD-001, PROD-003, PROD-004, PROD-006

**Sirayla yapilanlar:**

1. `W` Ustteki menuden Products sayfasi acilir
2. `T` Products sayfasinda All Products basliginin gorundugu dogrulanir

### Urun listesi birden fazla urun icerir

Urun listesinin bos ya da tek urunlu olmadigi kontrol edilir (belirli bir sayi beklenmez, katalog degisebilir).

**Kullanildigi senaryolar:** PROD-001

**Sirayla yapilanlar:**

1. `T` Urun listesinin birden fazla urun icerdigi dogrulanir

### Listede <urun> urunu bulunur

Bilinen bir urunun listede yer aldigi kontrol edilir.

**Kullanildigi senaryolar:** PROD-001

**Sirayla yapilanlar:**

1. `T` Listede "<urun>" urununun bulundugu dogrulanir

### Kullanici <terim> terimini arar ve sonuclari bekler

Arama kutusuna terim yazilir, arama butonuna basilir ve sonuc sayfasinin yuklenmesi beklenir.

**Kullanildigi senaryolar:** PROD-003, PROD-004, PROD-006

**Sirayla yapilanlar:**

1. `W` Arama kutusuna "<terim>" yazilip arama butonuna basilir
2. `W` Arama sonuc sayfasinin yuklenmesi ve sonuclarin okunmasi beklenir

### Arama sonuclari bos degildir ve hepsi <terim> terimini icerir

Arama sonucunda en az bir urun listelenir ve listelenen her urunun adinda aranan terim gecer (harf buyuklugu onemsizdir).

**Kullanildigi senaryolar:** PROD-003, PROD-004

**Sirayla yapilanlar:**

1. `T` Arama sonuc listesinin bos olmadigi dogrulanir
2. `T` Sonuc listesindeki her urun adinin "<terim>" terimini icerdigi dogrulanir

### Arama sonuc listesi bos olur

Var olmayan bir terim aratilinca hicbir urun listelenmez ve sayfa hata vermez.

**Kullanildigi senaryolar:** PROD-006

**Sirayla yapilanlar:**

1. `T` Arama sonuc listesinin bos oldugu dogrulanir

## Sepet ve odeme adimlari

### Kullanici <id> numarali urunu sepete ekleyip sepete gider

Urun kartinin uzerine gelinince cikan "Add to cart" butonuna basilir, "Added!" penceresindeki "View Cart" baglantisiyla sepete gidilir.

**Kullanildigi senaryolar:** CART-001, CHK-002

**Sirayla yapilanlar:**

1. `W` "<id>" numarali urunun karti uzerine gelinip Add to cart butonuna basilir
2. `W` Added penceresindeki View Cart baglantisiyla sepete gidilir

### Sepette <adet> urun satiri vardir

Sepet tablosundaki satir sayisi kontrol edilir.

**Kullanildigi senaryolar:** CART-001

**Sirayla yapilanlar:**

1. `T` Sepetteki urun satiri sayisinin "<adet>" oldugu dogrulanir

### <id> numarali urunun adi <ad> kategorisi <kategori> fiyati <fiyat> adedi <adet> toplami <toplam> olarak gorunur

Sepet satirinda urunun adi, kategorisi, birim fiyati, adedi ve satir toplami kontrol edilir.

**Kullanildigi senaryolar:** CART-001

**Sirayla yapilanlar:**

1. `T` "<id>" numarali urunun sepet satirinda ad "<ad>" kategori "<kategori>" fiyat "<fiyat>" adet "<adet>" ve toplam "<toplam>" degerlerinin gorundugu dogrulanir

### Kullanici misafir olarak odemeye gecmeyi dener

Giris yapmamis (misafir) kullanici sepet sayfasinda "Proceed To Checkout" butonuna basar.

**Kullanildigi senaryolar:** CHK-002

**Sirayla yapilanlar:**

1. `W` Sepet sayfasinda Proceed To Checkout butonuna misafir olarak basilir

### Odeme icin giris uyarisi gorunur

Misafir odemeye gecemez; "Register / Login account to proceed on checkout" uyarisi ve giris baglantisi gorunur.

**Kullanildigi senaryolar:** CHK-002

**Sirayla yapilanlar:**

1. `T` Giris ya da kayit uyarisinin gorundugu dogrulanir

### Kullanici sepet sayfasinda kalir

Misafir odeme sayfasina gecemedigi icin sepet sayfasinda kalir.

**Kullanildigi senaryolar:** CHK-002

**Sirayla yapilanlar:**

1. `T` Kullanicinin sepet sayfasinda kaldigi dogrulanir
