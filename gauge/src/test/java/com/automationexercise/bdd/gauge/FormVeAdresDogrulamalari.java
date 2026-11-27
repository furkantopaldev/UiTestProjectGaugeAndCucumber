package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Form ve adres dogrulamalari (zorunlu alan durumu, sayfada kalma).
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class FormVeAdresDogrulamalari extends AdimTabani {

    /** Adresin /login ile bittigini dogrular. */
    @Step("Login sayfasinda kalinir")
    public void loginSayfasindaKalinir() {
        world().assertStillOnLoginPage();
    }

    /** Adresin /view_cart icerdigini dogrular. */
    @Step("Sepet sayfasinda kalinir")
    public void sepetSayfasindaKalinir() {
        world().assertStillOnCartPage();
    }

    /** E-posta kutusunun zorunlu alan uyarisi verip vermedigini dogrular (evet / hayir). */
    @Step("E-posta alani zorunlu alan durumu <durum> olur")
    public void epostaAlaniZorunluDurumu(String durum) {
        world().assertEmailFieldMissing(durum);
    }

    /** Sifre kutusunun zorunlu alan uyarisi verip vermedigini dogrular (evet / hayir). */
    @Step("Sifre alani zorunlu alan durumu <durum> olur")
    public void sifreAlaniZorunluDurumu(String durum) {
        world().assertPasswordFieldMissing(durum);
    }
}
