# Urunler (Products): arama ve harf buyuklugu

Tags: urunler, arama

Var olan bir urunun, farkli harf buyukluklerinde aratilmasi. Senaryo asagidaki tablonun her satiri icin bir kez calisir.

| case     | terim |
|----------|-------|
| PROD-003 | jeans |
| PROD-004 | JEANS |
| PROD-004 | JeAnS |

## PROD-003 PROD-004 Var olan urunu arama, buyuk ve kucuk harf

Tags: pozitif, esdeger-bolum, PROD-003, PROD-004

Kosul: Products sayfasi acik.
Veri: Terimler: jeans (PROD-003), JEANS ve JeAnS (PROD-004). Harf buyuklugu sonucu degistirmemelidir.

* Kullanici ana sayfayi acar
* Kullanici Products sayfasini acar
* Kullanici <terim> terimini arar ve sonuclari bekler
* Arama sonuclari bos degildir ve hepsi <terim> terimini icerir
