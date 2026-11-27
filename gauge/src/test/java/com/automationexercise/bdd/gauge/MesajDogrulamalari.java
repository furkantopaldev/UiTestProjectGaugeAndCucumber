package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Hata, uyari ve onay dogrulamalari (hata mesajlari, misafir uyarisi, siparis onay mesaji ve fatura baglantisi).
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class MesajDogrulamalari extends AdimTabani {

    /** Kayit sirasindaki hata mesajinin metnini dogrular. */
    @Step("Kayit hata mesaji <mesaj> olarak gorunur")
    public void kayitHataMesajiGorunur(String mesaj) {
        world().assertSignupError(mesaj);
    }

    /** Giris sirasindaki hata mesajinin metnini dogrular. */
    @Step("Giris hata mesaji <mesaj> olarak gorunur")
    public void girisHataMesajiGorunur(String mesaj) {
        world().assertLoginError(mesaj);
    }

    /** Giris hata mesajinin ekranda olmadigini dogrular. */
    @Step("Giris hata mesaji gorunmez")
    public void girisHataMesajiGorunmez() {
        world().assertLoginErrorHidden();
    }

    /** Odeme icin giris ya da kayit uyarisinin ve baglantisinin gorundugunu dogrular. */
    @Step("Misafire giris ya da kayit uyarisi gorunur")
    public void misafirUyarisiGorunur() {
        world().assertCheckoutPromptShown();
    }

    /** Siparis onay mesajinin metnini dogrular. */
    @Step("Siparis onay mesaji <mesaj> olarak gorunur")
    public void siparisOnayMesajiGorunur(String mesaj) {
        world().assertOrderConfirmation(mesaj);
    }

    /** Siparis onay sayfasinda Download Invoice baglantisinin gorundugunu dogrular. */
    @Step("Fatura indirme baglantisi gorunur")
    public void faturaIndirmeBaglantisiGorunur() {
        world().assertInvoiceLinkVisible();
    }
}
