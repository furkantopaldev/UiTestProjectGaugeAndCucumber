# Kayit (Register)

Tags: kimlik-dogrulama, kayit

Yeni kullanicinin kaydolmasi ve ayni e-postayla ikinci kez kayit olunamamasi.

## AUTH-001 Yeni kullanici ile basarili kayit

Tags: pozitif, kritik, AUTH-001

Kosul: Ana sayfa acik, oturum kapali, e-posta daha once kayit edilmemis.
Veri: Ad: TestUser. E-posta: her calistirmada benzersiz uretilir. Test sonunda hesap silinir.

* Kullanici ana sayfayi acar
* Kullanici Signup Login sayfasini acar
* Kullanici "TestUser" adi ve "benzersiz bir e-posta" e-postasi ile kayit formunu baslatir
* Hesap bilgileri formu doldurulup hesap olusturulur
* Hesap olusturuldu mesaji gorunur
* Kullanici Continue butonuna basar
* Menude giris yapan kullanicinin adi gorunur
* Kullanici hesabini siler
* Hesap silindi mesaji gorunur

## AUTH-002 Kayitli e-posta ile tekrar kayit

Tags: negatif, kritik, AUTH-002

Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
Veri: Kayitli kullanicinin adi ve e-postasi.

* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli kullanicinin adi ve e-postasi ile tekrar kayit olmayi dener
* Kayit reddedilir ve "Email Address already exist!" hata mesaji gorunur
