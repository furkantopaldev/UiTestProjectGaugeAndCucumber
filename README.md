# 3.2 Hafta: Test Senaryolari (Gauge ve Cucumber)

Bu klasor, projede **locator'lari verilen ve otomatiklestirilen 15 manuel test case'in** senaryolarini ve bu senaryolari **gercekten calistiran kodu** icerir. Ayni senaryolar iki araca gore yazilmistir:

| Klasor | Arac | Senaryo dosyasi | Ayrinti nerede? | Calistirma |
|---|---|---|---|---|
| `gauge/` | Gauge | `.spec` (kisa) | `.cpt` concept dosyalarinda (uzun, ayrintili) | `mvn test-compile gauge:execute` |
| `cucumber/` | Cucumber | `.feature` (kisa) | `ADIM-SOZLUGU.md` ve `CucumberSteps.java` | `mvn test` |

**Temel fikir:** senaryo dosyalari KISA ve herkesin anlayacagi dildedir. Ekranda tam olarak neyin yapildigi ise ayri bir yerde ADIM ADIM anlatilir. Bilmeyen biri once kisa senaryoyu okuyup ne test edildigini anlar, merak ederse ayrintiya iner.

## 1. Klasor yapisi

```text
3.2Hafta_Butun_Test_Senaryolari/
  README.md                         bu dosya
  gauge/
    README.md                       Gauge okuma ve calistirma rehberi
    pom.xml                         Maven + Gauge ayarlari
    manifest.json                   Gauge proje tanimi
    specs/01-kimlik-dogrulama/*.spec   KISA senaryolar (kayit, giris, cikis)
    specs/02-urunler/*.spec
    specs/03-sepet-ve-odeme/*.spec
    specs/concepts/*.cpt            UZUN, AYRINTILI adimlar
    src/test/java/.../bdd/BddWorld.java            ortak calisan kod
    src/test/java/.../bdd/gauge/StepImplementation.java   Gauge adim kodu
  cucumber/
    README.md                       Cucumber okuma ve calistirma rehberi
    pom.xml                         Maven + Cucumber ayarlari
    ADIM-SOZLUGU.md                 UZUN, AYRINTILI adimlar
    src/test/resources/features/    KISA senaryolar (.feature)
    src/test/java/.../bdd/BddWorld.java            ortak calisan kod
    src/test/java/.../bdd/cucumber/   Hooks, CucumberSteps, iki calistirici (runner)
```

## 2. Bu klasor mevcut projeye nasil baglanir?

Test kodunu (Page Object, WaitHelper, DriverFactory, ConfigReader) yeniden yazmadik; **mevcut `3.1_Hafta_Yapilacaklar` projesindeki sinif katmani aynen kullanilir.** Iki `pom.xml` o projenin `src/test/java` klasorunu derlemeye ekler (yalnizca `tests`, `base` ve `listeners` paketleri disarida birakilir) ve `config.properties` dosyasini oradan alir.
- Varsayilan yol: `../../3.1_Hafta_Yapilacaklar` (yani iki klasor yan yana, ayni ust klasorde olmali).
- Farkliysa: `mvn test "-Dana.proje=C:/yol/3.1_Hafta_Yapilacaklar"` (PowerShell'de `-D` parametresini tirnak icine alin).
- Mevcut projedeki Page Object katmani degisirse bu paket de ona gore guncellenmelidir.

## 3. Bilmeyen biri nasil okur? (3 adim)

1. **Senaryoyu oku** (`.spec` ya da `.feature`): kisa, birkac satir. "Ne test ediliyor?" sorusunun cevabi buradadir.
2. **Merak ettigin satirin ayrintisina bak:** Gauge'da satirdaki cumleyle ayni isimli concept'e (`specs/concepts/*.cpt`), Cucumber'da `ADIM-SOZLUGU.md` icindeki ayni isimli basliga git.
3. **`Kosul:` ve `Veri:` satirlarina bak:** her senaryonun basinda baslangic durumu ve kullanilan degerler yazilidir.

### Ornek: AUTH-013 Dogru e-posta ve sifre ile giris

**Gauge (kisa):**

```text
* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli e-posta ve sifresiyle giris yapar
* Kullanici ana sayfada giris yapmis olarak gorunur
```

**Cucumber (kisa):**

```gherkin
Given Sistemde kayitli bir kullanici vardir ve oturum kapalidir
When Kullanici kayitli e-posta ve sifresiyle giris yapar
Then Kullanici ana sayfada giris yapmis olarak gorunur
```

**Ayrinti (Gauge `.cpt` icinde, ikinci satirin karsiligi):**

```text
# Kullanici kayitli e-posta ve sifresiyle giris yapar
Kayitli kullanici, kayit olurken kullandigi e-posta ve sifreyle giris yapar.

* Kullanici Signup Login sayfasini acar
* Giris formuna kayitli e-posta ve sifre yazilip Login butonuna basilir
```

Senaryo 3 satir; ikinci satirin arkasinda ise "Signup Login sayfasini ac, giris formuna kayitli e-posta ve sifreyi yaz, Login'e bas" adimlari ayri ayri yazilidir. Birinci satir (`Sistemde kayitli bir kullanici vardir ve oturum kapalidir`) daha da uzundur: kayit olma ve cikis yapma adimlarini icerir.

## 4. Kapsam: hangi case hangi dosyada?

| Case | Senaryo | Gauge | Cucumber |
|---|---|---|---|
| AUTH-001 | AUTH-001 Yeni kullanici ile basarili kayit | `specs/01-kimlik-dogrulama/kayit.spec` | `features/01-kimlik-dogrulama/kayit.feature` |
| AUTH-002 | AUTH-002 Kayitli e-posta ile tekrar kayit | `specs/01-kimlik-dogrulama/kayit.spec` | `features/01-kimlik-dogrulama/kayit.feature` |
| AUTH-013 | AUTH-013 Dogru e-posta ve sifre ile giris | `specs/01-kimlik-dogrulama/giris.spec` | `features/01-kimlik-dogrulama/giris.feature` |
| AUTH-014 | AUTH-014 Kayitli e-posta, yanlis sifre | `specs/01-kimlik-dogrulama/giris.spec` | `features/01-kimlik-dogrulama/giris.feature` |
| AUTH-015 | AUTH-015 Kayitsiz e-posta ile giris | `specs/01-kimlik-dogrulama/giris.spec` | `features/01-kimlik-dogrulama/giris.feature` |
| AUTH-016 | AUTH-016 AUTH-017 AUTH-018 Bos alanlarla giris | `specs/01-kimlik-dogrulama/giris-bos-alanlar.spec` | `features/01-kimlik-dogrulama/giris-bos-alanlar.feature` |
| AUTH-017 | AUTH-016 AUTH-017 AUTH-018 Bos alanlarla giris | `specs/01-kimlik-dogrulama/giris-bos-alanlar.spec` | `features/01-kimlik-dogrulama/giris-bos-alanlar.feature` |
| AUTH-018 | AUTH-016 AUTH-017 AUTH-018 Bos alanlarla giris | `specs/01-kimlik-dogrulama/giris-bos-alanlar.spec` | `features/01-kimlik-dogrulama/giris-bos-alanlar.feature` |
| AUTH-019 | AUTH-019 Oturumu kapatma | `specs/01-kimlik-dogrulama/cikis.spec` | `features/01-kimlik-dogrulama/cikis.feature` |
| PROD-001 | PROD-001 Tum urunlerin goruntulenmesi | `specs/02-urunler/urunler.spec` | `features/02-urunler/urunler.feature` |
| PROD-003 | PROD-003 PROD-004 Var olan urunu arama, buyuk ve kucuk harf | `specs/02-urunler/urun-arama.spec` | `features/02-urunler/urun-arama.feature` |
| PROD-004 | PROD-003 PROD-004 Var olan urunu arama, buyuk ve kucuk harf | `specs/02-urunler/urun-arama.spec` | `features/02-urunler/urun-arama.feature` |
| PROD-006 | PROD-006 Var olmayan urun arama | `specs/02-urunler/urunler.spec` | `features/02-urunler/urunler.feature` |
| CART-001 | CART-001 Urun listesinden sepete ekleme | `specs/03-sepet-ve-odeme/sepet-odeme.spec` | `features/03-sepet-ve-odeme/sepet-odeme.feature` |
| CHK-002 | CHK-002 Misafir kullanici odeme akisi engeli | `specs/03-sepet-ve-odeme/sepet-odeme.spec` | `features/03-sepet-ve-odeme/sepet-odeme.feature` |

15 case, 12 senaryo (3 senaryo tablo satirlariyla birden fazla kez calisir), 7 senaryo dosyasi. Maven'in sayacinda: Cucumber'da 13 normal + 2 karantina calistirmasi gorunur (tablolu senaryolar satir basina sayilir).

### Etiketler

| Etiket | Anlami |
|---|---|
| `pozitif` | Dogru kullanimda sistem calisiyor mu? |
| `negatif` | Yanlis kullanimda sistem dogru tepki veriyor mu? |
| `kritik` | Is acisindan en onemli senaryolar |
| `sinir-deger` | Bos ya da alisilmadik girdi |
| `esdeger-bolum` | Ayni sonucu veren girdilerden ornekler |
| `known-issue` | Karantina: sepete ekleme adimindaki aralikli kararsizlik nedeniyle toplu kosudan cikarildi |
| `AUTH-001` gibi | 2. haftadaki manuel test case numarasi |

## 5. Calistirma ozeti

```text
# Cucumber (karantina disi)         cd cucumber  &&  mvn clean test
# Cucumber (yalnizca karantina)     cd cucumber  &&  mvn test -Dtest=CucumberKnownIssueRunner
# Gauge (once: gauge install java)  cd gauge     &&  mvn test-compile gauge:execute
```

Ayrintilar ve onkosullar (JDK 17, Maven, Gauge) her klasorun kendi `README.md` dosyasindadir.

## 6. Durust durum

- **Java kodu derleme duzeyinde kontrol edildi** (ortak `BddWorld`, Gauge ve Cucumber adim siniflari, runner'lar), ama **gercek kutuphanelerle degil**: kullandigimiz Selenium, TestNG, Allure, Cucumber ve Gauge siniflarinin imzalarini taklit eden kucuk yer tutucularla derlendi. Bu, cagri sayisi ve metot adlarinin tutarliligini kanitlar; **site uzerinde calistirilmadi**.
- `BddWorld`'un sayfa nesnelerine yaptigi cagrilarin buyuk kismi, daha once calistirdigin Cucumber paketinde (13/14 gecti) kullanilan metotlardir; yenileri `HomePage.getTitle()` ve `isLogoDisplayed()` (HomePageTest'te kullaniliyor) ile kayit akisinin iki parcaya ayrilmasidir.
- **Gauge calistirma yapilandirmasi** (`gauge-maven-plugin`, `specsDir`, `getIsFailing()`) hala Gauge ile denenmedi.
- Senaryo metinleri Turkce karaktersizdir (ASCII).
- Geri kalan 38 manuel case (kayit alanlari, urun detay ve filtre, sepet, odeme, ana sayfa) **sonra eklenecek**; onlar icin daha once 53 case'lik senaryo seti hazirlanmisti ve ayni yapiya tasinabilir.
