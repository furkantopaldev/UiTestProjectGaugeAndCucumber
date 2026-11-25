@urunler @arama
Feature: Urunler (Products): arama ve harf buyuklugu
  Var olan bir urunun, farkli harf buyukluklerinde aratilmasi. Senaryo asagidaki tablonun her satiri icin bir kez calisir.

  @pozitif @esdeger-bolum @PROD-003 @PROD-004
  Scenario Outline: <case> Var olan urunu arama, buyuk ve kucuk harf
    # Kosul: Products sayfasi acik.
    # Veri: Terimler: jeans (PROD-003), JEANS ve JeAnS (PROD-004). Harf buyuklugu sonucu degistirmemelidir.
    Given Kullanici ana sayfayi acar
    And Kullanici Products sayfasini acar
    When Kullanici "<terim>" terimini arar ve sonuclari bekler
    Then Arama sonuclari bos degildir ve hepsi "<terim>" terimini icerir

    Examples:
      | case     | terim |
      | PROD-003 | jeans |
      | PROD-004 | JEANS |
      | PROD-004 | JeAnS |
