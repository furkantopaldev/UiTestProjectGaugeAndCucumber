package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Sayfa basligi dogrulamalari.
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class BaslikDogrulamalari extends AdimTabani {

    /** Hesap olusturuldu sayfasinin basligini dogrular. */
    @Step("Hesap olusturuldu basligi <baslik> olarak gorunur")
    public void hesapOlusturulduBasligiGorunur(String baslik) {
        world().assertAccountCreatedTitle(baslik);
    }

    /** Hesap silindi sayfasinin basligini dogrular. */
    @Step("Hesap silindi basligi <baslik> olarak gorunur")
    public void hesapSilindiBasligiGorunur(String baslik) {
        world().assertAccountDeletedTitle(baslik);
    }

    /** Giris formunun basliginin gorundugunu dogrular. */
    @Step("Login sayfasinda giris formu gorunur")
    public void girisFormuGorunur() {
        world().assertLoginFormDisplayed();
    }

    /** Checkout sayfasinda teslimat adresinin ve fatura adresinin gorundugunu dogrular. */
    @Step("Checkout sayfasi acilir ve teslimat ile fatura adresi gorunur")
    public void checkoutSayfasiAcilirVeAdreslerGorunur() {
        world().assertCheckoutPageOpened();
    }

    /** Siparis onay sayfasinin basligini dogrular. */
    @Step("Siparis verildi basligi <baslik> olarak gorunur")
    public void siparisVerildiBasligiGorunur(String baslik) {
        world().assertOrderPlacedTitle(baslik);
    }
}
