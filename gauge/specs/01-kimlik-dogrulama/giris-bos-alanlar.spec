# Giris (Login): bos alanlar

Tags: kimlik-dogrulama, giris

Giris formu bos alanlarla gonderilmeye calisilir. Senaryo asagidaki tablonun her satiri icin bir kez calisir; "(bos)" degeri o alanin bos birakilacagini gosterir.

| case     | eposta           | sifre      | eposta_eksik | sifre_eksik |
|----------|------------------|------------|--------------|-------------|
| AUTH-016 | (bos)            | (bos)      | evet         | evet        |
| AUTH-017 | test@example.com | (bos)      | hayir        | evet        |
| AUTH-018 | (bos)            | Test@12345 | evet         | hayir       |

## AUTH-016 AUTH-017 AUTH-018 Bos alanlarla giris

Tags: negatif, sinir-deger, AUTH-016, AUTH-017, AUTH-018

Kosul: Giris sayfasi acik.
Veri: Uc kombinasyon: ikisi de bos, yalnizca sifre bos, yalnizca e-posta bos.

* Kullanici ana sayfayi acar
* Kullanici Signup Login sayfasini acar
* Kullanici giris formunu <eposta> e-postasi ve <sifre> sifresiyle gondermeyi dener
* Giris formu gonderilmez ve e-posta alani <eposta_eksik> sifre alani <sifre_eksik> olarak isaretlenir
