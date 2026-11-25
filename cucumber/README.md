# Cucumber Klasoru

Cucumber, test senaryolarini **Gherkin** dilinde `.feature` dosyalarina yazdirir. Her senaryo `Given` (baslangic), `When` (islem), `Then` (beklenen) cumlelerinden olusur.

## 1. Kisa senaryo, uzun sozluk

`.feature` dosyalarindaki her satir kisa bir **is adimidir**. O adimin ekranda sirayla neler yaptigi `ADIM-SOZLUGU.md` icinde ayni isimli baslik altinda, Java karsiligi ise `CucumberSteps.java` icinde yazilidir (ikisi birebir aynidir).

**Senaryo (`giris.feature`):**

```gherkin
Given Sistemde kayitli bir kullanici vardir ve oturum kapalidir
When Kullanici kayitli e-posta ve "YanlisSifre!1" sifresiyle giris yapar
Then Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur
```

**Ikinci satirin ayrintisi (`ADIM-SOZLUGU.md`):**

```text
### Kullanici kayitli e-posta ve <sifre> sifresiyle giris yapar

Kayitli e-posta ile, ama kayitli olmayan bir sifreyle giris denenir.

Sirayla yapilanlar:
1. (alt adim) Kullanici Signup Login sayfasini acar
2. `W` Giris formuna kayitli e-posta ve "<sifre>" sifresi yazilip Login butonuna basilir
```

## 2. `.feature` dosyasini okuma anahtari

| Yazilan | Anlami |
|---|---|
| `@etiket` (dosyanin ustunde) | Dosyadaki tum senaryolara uygulanan etiketler |
| `Feature:` | Dosyanin konusu |
| `@etiket` (senaryonun ustunde) | Senaryonun turu ve case numarasi |
| `Scenario:` | Tek bir senaryo |
| `Scenario Outline:` + `Examples:` | Ayni senaryoyu tablodaki her satir icin bir kez calistiran sablon |
| `# Kosul:` ve `# Veri:` | Baslangic durumu ve kullanilan degerler (yorum satirlari) |
| `Given` / `When` / `Then` | Baslangic / islem / beklenen sonuc |
| `And` | Bir onceki satirla ayni turden adim |
| `"deger"` | Adima verilen deger |
| `"<sutun>"` | Examples tablosundan gelen deger |

## 3. Klasor yapisi

```text
cucumber/
  pom.xml
  ADIM-SOZLUGU.md
  src/test/resources/features/   *.feature (standart Maven/Cucumber konumu)
  src/test/java/com/automationexercise/bdd/
      BddWorld.java              ortak calisan kod (mevcut Page Object'leri cagirir)
      cucumber/Hooks.java        senaryo oncesi/sonrasi: tarayici ac, temizle, kapat
      cucumber/CucumberSteps.java   cumle -> kod eslemeleri (otomatik uretilmistir)
      cucumber/CucumberRunner.java            karantina disi senaryolar
      cucumber/CucumberKnownIssueRunner.java  yalnizca karantina (@known-issue)
```

## 4. Calistirma

Onkosullar: JDK 17 ve Maven. Mevcut proje klasoru (`3.1_Hafta_Yapilacaklar`) bu klasorle ayni ust klasorde olmali (aksi halde `-Dana.proje=...`).

```text
cd cucumber
mvn clean test                                  karantina disi senaryolar
mvn test -Dtest=CucumberKnownIssueRunner          yalnizca CART-001 ve CHK-002
```

Rapor: `target/cucumber-report.html` (karantina icin `target/cucumber-known-issue-report.html`). Hata aninda ekran goruntusu `target/screenshots` klasorune kaydedilir.

- `mvn test` komutu kendiliginden `CucumberRunner`'i secer; `-Dtest=...` verilirse o calistirici kullanilir.
- **Otomatik yeniden deneme yok:** site "heavy load" sayfasi dondururse senaryo kalabilir; yeniden calistirmak yeterlidir.
- Tek senaryo icin (denenmedi): `mvn test "-Dcucumber.filter.tags=@AUTH-013"`.
