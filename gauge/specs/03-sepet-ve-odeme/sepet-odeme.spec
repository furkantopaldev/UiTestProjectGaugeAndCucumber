# Sepet ve Odeme 

Tags: sepet, odeme

Sepete ekleme ve misafirin odemeye gecememesi. Sepete ekleme adimindaki aralikli kararsizlik nedeniyle karantinadadir.

## CART-001 Urun listesinden sepete ekleme

Tags: pozitif, CART-001

Kosul: Sepet bos, Products sayfasi acik.
Veri: Urun: Blue Top (Rs. 500), numarasi 1.

* Kullanici ana sayfayi acar
* Kullanici Products sayfasini acar
* Kullanici "1" numarali urunu sepete ekleyip sepete gider
* Sepette "1" urun satiri vardir
* "1" numarali urunun adi "Blue Top" kategorisi "Women &gt; Tops" fiyati "Rs. 500" adedi "1" toplami "Rs. 500" olarak gorunur

## CHK-002 Misafir kullanici odeme akisi engeli

Tags: negatif, CHK-002

Kosul: Oturum kapali, sepete urun eklenebiliyor.
Veri: Urun: Blue Top, numarasi 1.

* Kullanici ana sayfayi acar
* Kullanici Products sayfasini acar
* Kullanici "1" numarali urunu sepete ekleyip sepete gider
* Kullanici misafir olarak odemeye gecmeyi dener
* Odeme icin giris uyarisi gorunur
* Kullanici sepet sayfasinda kalir
