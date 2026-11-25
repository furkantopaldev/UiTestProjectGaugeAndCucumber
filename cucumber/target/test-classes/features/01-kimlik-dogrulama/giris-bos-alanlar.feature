@kimlik-dogrulama @giris
Feature: Giris (Login): bos alanlar
  Giris formu bos alanlarla gonderilmeye calisilir. Senaryo asagidaki tablonun her satiri icin bir kez calisir; "(bos)" degeri o alanin bos birakilacagini gosterir.

  @negatif @sinir-deger @AUTH-016 @AUTH-017 @AUTH-018
  Scenario Outline: <case> Bos alanlarla giris
    # Kosul: Giris sayfasi acik.
    # Veri: Uc kombinasyon: ikisi de bos, yalnizca sifre bos, yalnizca e-posta bos.
    Given Kullanici ana sayfayi acar
    And Kullanici Signup Login sayfasini acar
    When Kullanici giris formunu "<eposta>" e-postasi ve "<sifre>" sifresiyle gondermeyi dener
    Then Giris formu gonderilmez ve e-posta alani "<eposta_eksik>" sifre alani "<sifre_eksik>" olarak isaretlenir

    Examples:
      | case     | eposta           | sifre      | eposta_eksik | sifre_eksik |
      | AUTH-016 | (bos)            | (bos)      | evet         | evet        |
      | AUTH-017 | test@example.com | (bos)      | hayir        | evet        |
      | AUTH-018 | (bos)            | Test@12345 | evet         | hayir       |
