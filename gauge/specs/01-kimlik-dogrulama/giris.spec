# Giris (Login)

Tags: kimlik-dogrulama, giris

Kayitli kullanicinin giris yapmasi, yanlis sifre ve kayitsiz e-posta ile giris denemeleri.

## AUTH-013 Dogru e-posta ve sifre ile giris

Tags: pozitif, kritik, AUTH-013

Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
Veri: E-posta ve sifre: kayit sirasinda kullanilanlar.

* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli e-posta ve sifresiyle giris yapar
* Kullanici ana sayfada giris yapmis olarak gorunur

## AUTH-014 Kayitli e-posta, yanlis sifre

Tags: negatif, kritik, AUTH-014

Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
Veri: E-posta: kayitli e-posta. Sifre: YanlisSifre!1.

* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli e-posta ve "YanlisSifre!1" sifresiyle giris yapar
* Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur

## AUTH-015 Kayitsiz e-posta ile giris

Tags: negatif, kritik, AUTH-015

Kosul: Oturum kapali, e-posta sistemde kayitli degil.
Veri: E-posta: her kosuda kayitsiz bir e-posta uretilir. Sifre: Test@12345.

* Kullanici ana sayfayi acar
* Kullanici Signup Login sayfasini acar
* Giris hata mesaji henuz gorunmez
* Kullanici kayitsiz bir e-posta ve "Test@12345" sifresiyle giris yapar
* Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur
