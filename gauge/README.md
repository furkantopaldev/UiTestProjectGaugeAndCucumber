# Gauge Klasoru

Gauge, test senaryolarini duz metin dosyalarina (Markdown'a benzer) yazdirir: senaryo dosyasi `.spec`, tekrar eden adim gruplari `.cpt` (concept) uzantilidir.

## 1. Uc katman: kisa, ayrintili, kod

| Katman | Dosya | Uzunluk | Kime hitap eder? |
|---|---|---|---|
| 1. Senaryo | `specs/<modul>/*.spec` | Kisa (3-9 satir) | Herkese: "ne test ediliyor?" |
| 2. Concept | `specs/concepts/*.cpt` | Uzun (her concept 1-8 adim) | "Tam olarak ne yapiliyor?" diye merak edene |
| 3. Adim kodu | `src/test/java/.../gauge/StepImplementation.java` | Kod | Testi yazan muhendise |

Concept'teki **her yildizli satir Java'da gercekten calisan bir adimdir** (StepImplementation icinde tek satirlik bir `@Step` metodu).

## 2. `.spec` dosyasini okuma anahtari

| Yazilan | Anlami |
|---|---|
| `# Baslik` | Dosyanin konusu |
| `Tags:` (baslik altinda) | Dosyadaki tum senaryolara uygulanan etiketler |
| `## Baslik` | Tek bir senaryo (case numarasiyla baslar) |
| `Tags:` (senaryo altinda) | O senaryonun etiketleri |
| `Kosul:` ve `Veri:` | Baslangic durumu ve kullanilan degerler (aciklama satirlari) |
| `* cumle` | Bir adim; cumle ayni isimli concept'e baglidir |
| `"deger"` | Adima verilen sabit deger |
| Dikey cizgili tablo | Veri tablosu: o dosyadaki senaryo her satir icin bir kez calisir |
| `<sutun>` | Tablodaki sutunun degeri |

## 3. `.cpt` dosyasini okuma anahtari

| Yazilan | Anlami |
|---|---|
| `# Concept adi` | Senaryolarda tek satir olarak yazilan cumlenin kendisi |
| Basligin altindaki duz metin | Ne ise yaradigi ve hangi senaryolarda kullanildigi |
| `* cumle` | Ayrintili adimlar (yapilanlar ve dogrulananlar) |
| `<parametre>` | Senaryodan gelen deger |

Bir concept baska bir concept'i de cagirabilir. Ornegin `Sistemde kayitli bir kullanici vardir ve oturum kapalidir`, once `Yeni bir kullanici kaydedilir`, sonra cikis adimlarini calistirir.

### Ornek: kisa senaryo, uzun concept

**Senaryo (`giris.spec`):**

```text
* Sistemde kayitli bir kullanici vardir ve oturum kapalidir
* Kullanici kayitli e-posta ve "YanlisSifre!1" sifresiyle giris yapar
* Giris reddedilir ve "Your email or password is incorrect!" hata mesaji gorunur
```

**Ikinci satirin ayrintisi (`hesap.cpt`):**

```text
# Kullanici kayitli e-posta ve <sifre> sifresiyle giris yapar
Kayitli e-posta ile, ama kayitli olmayan bir sifreyle giris denenir.

* Kullanici Signup Login sayfasini acar
* Giris formuna kayitli e-posta ve <sifre> sifresi yazilip Login butonuna basilir
```

## 4. Bu projedeki yazim kurallari

- **`.cpt` dosyasinda `#` ile baslayan her satir bir concept'tir**; bu yuzden dosya basligi yazilmaz.
- **Adim metninde `"`, `<`, `>` karakterleri ayrilmistir.** Degerin kendisinde gerekirse `&lt;` ve `&gt;` yazilir (ornek: `Women &gt; Tops`); `BddWorld` bunu geri cevirir.
- **`(bos)`** tablo ve adimlarda "bu alan bos birakilir" demektir.
- **Tablo spec'in tamamina uygulanir**, bu yuzden tablolu senaryolar kendi dosyalarinda durur (`giris-bos-alanlar.spec`, `urun-arama.spec`).
- Tablodaki `case` sutunu yalnizca hangi manuel case oldugunu gosterir.

## 5. Calistirma

Onkosullar: JDK 17, Maven, [Gauge](https://docs.gauge.org) ve Java eklentisi.

```text
gauge install java
gauge install html-report
gauge -v          (java eklentisi surumunu gorun; pom.xml'deki gauge-java.version ile ayni olmali)

cd gauge
mvn test-compile gauge:execute
```

Karantinadaki iki senaryoyu (etiket `known-issue`) disarida birakmak icin: `mvn test-compile gauge:execute "-Dtags=!known-issue"` (denenmedi).
Rapor: `reports/html-report/index.html`. Hata aninda ekran goruntusu `target/screenshots` klasorune kaydedilir.

> **Durust not:** Gauge yapilandirmasi (Maven eklentisi ve `specsDir`) belgelere gore yazildi ama Gauge ile calistirilmadi. Takilirsaniz bos bir klasorde `gauge init java_maven` ile olusan sablonla karsilastirin.
