package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Sayfa acma ve sayfaya gitme adimlari.
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class NavigasyonAdimlari extends AdimTabani {

    /** Ana sayfanin basligini ve logosunu dogrular. */
    @Step("Ana sayfa acilir ve dogrulanir")
    public void anaSayfaAcilirVeDogrulanir() {
        world().assertHomePageOpened();
    }

    /** Menuden Signup / Login sayfasini acar ve giris formunu dogrular. */
    @Step("Signup Login sayfasi acilir")
    public void signupLoginSayfasiAcilir() {
        world().openLoginPage();
        world().assertLoginFormDisplayed();
    }

    /** Menuden Products sayfasini acar ve All Products basligini dogrular. */
    @Step("Products sayfasi acilir")
    public void urunlerSayfasiAcilir() {
        world().openProductsPage();
        world().assertAllProductsTitle();
    }

    /** Dogrudan ana sayfa adresini acar. */
    @Step("Ana sayfaya gidilir")
    public void anaSayfayaGidilir() {
        world().openHomePage();
    }
}
