# Siparis akisi (E2E)

Tags: e2e, regresyon, sepet, odeme

Ana akis: giris yapan kullanici urun ekler, sepeti gorur ve odeme sayfasindan siparisi tamamlar. Regresyon kosusunun ana senaryosudur; tum spec dosyalariyla birlikte calisir, tek basina calistirmak icin e2e etiketi kullanilir.

## E2E-001 Giris yapan kullanici urun ekleyip sepetten odeyerek siparisi tamamlar

Tags: pozitif, kritik, e2e, regresyon, E2E-001, CHK-001

Kosul: Kayitli bir kullanici vardir, oturum kapalidir.
Veri: Urun: Blue Top (numara 1, Rs. 500). Kart: Test User, 4111111111111111 (sahte), CVC 123, son kullanma 12/2030. Siparis notu: Deneme.

* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli e-posta ve sifresiyle giris yapar
* Kullanici ana sayfada giris yapmis olarak gorunur
* Kullanici Products sayfasini acar
* Kullanici "1" numarali urunu sepete ekleyip sepete gider
* Sepette "1" urun satiri vardir
* "1" numarali urunun adi "Blue Top" kategorisi "Women &gt; Tops" fiyati "Rs. 500" adedi "1" toplami "Rs. 500" olarak gorunur
* Kullanici odemeye gecer
* Kullanici siparis notuna "Deneme" yazip Place Order butonuna basar
* Kullanici kart sahibi "Test User" kart no "4111111111111111" cvc "123" son kullanma "12" ve "2030" ile odemeyi onaylar
* Siparis basariyla tamamlanir
