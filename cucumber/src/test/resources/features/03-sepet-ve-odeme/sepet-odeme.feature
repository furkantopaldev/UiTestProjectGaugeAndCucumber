@sepet @odeme @known-issue
Feature: Sepet ve Odeme (karantina)
  Sepete ekleme ve misafirin odemeye gecememesi. Sepete ekleme adimindaki aralikli kararsizlik nedeniyle karantinadadir (known-issue etiketi).

  @pozitif @known-issue @CART-001
  Scenario: CART-001 Urun listesinden sepete ekleme
    # Kosul: Sepet bos, Products sayfasi acik.
    # Veri: Urun: Blue Top (Rs. 500), numarasi 1.
    Given Kullanici ana sayfayi acar
    And Kullanici Products sayfasini acar
    When Kullanici "1" numarali urunu sepete ekleyip sepete gider
    Then Sepette "1" urun satiri vardir
    And "1" numarali urunun adi "Blue Top" kategorisi "Women > Tops" fiyati "Rs. 500" adedi "1" toplami "Rs. 500" olarak gorunur

  @negatif @known-issue @CHK-002
  Scenario: CHK-002 Misafir kullanici odeme akisi engeli
    # Kosul: Oturum kapali, sepete urun eklenebiliyor.
    # Veri: Urun: Blue Top, numarasi 1.
    Given Kullanici ana sayfayi acar
    And Kullanici Products sayfasini acar
    When Kullanici "1" numarali urunu sepete ekleyip sepete gider
    And Kullanici misafir olarak odemeye gecmeyi dener
    Then Odeme icin giris uyarisi gorunur
    And Kullanici sepet sayfasinda kalir
