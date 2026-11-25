@urunler
Feature: Urunler (Products)
  Urun listesi ve var olmayan urun aramasi.

  @pozitif @kritik @PROD-001
  Scenario: PROD-001 Tum urunlerin goruntulenmesi
    # Kosul: Ana sayfa acik, giris gerekmez.
    # Veri: Veri yok. Bilinen urun: Blue Top.
    Given Kullanici ana sayfayi acar
    When Kullanici Products sayfasini acar
    Then Urun listesi birden fazla urun icerir
    And Listede "Blue Top" urunu bulunur

  @negatif @sinir-deger @PROD-006
  Scenario: PROD-006 Var olmayan urun arama
    # Kosul: Products sayfasi acik.
    # Veri: Arama terimi: asdasd.
    Given Kullanici ana sayfayi acar
    And Kullanici Products sayfasini acar
    When Kullanici "asdasd" terimini arar ve sonuclari bekler
    Then Arama sonuc listesi bos olur
