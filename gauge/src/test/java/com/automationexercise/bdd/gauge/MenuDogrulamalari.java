package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Menu ve oturum durumu dogrulamalari (kullanici adi, Logout ve Signup / Login baglantilari).
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class MenuDogrulamalari extends AdimTabani {

    /** Menudeki Logged in as adinin kayit adiyla ayni oldugunu dogrular. */
    @Step("Menudeki kullanici adi kayit adiyla ayni gorunur")
    public void kullaniciAdiMenudeGorunur() {
        world().assertLoggedInUsername();
    }

    /** Menude Logout baglantisinin gorundugunu dogrular. */
    @Step("Menude Logout baglantisi gorunur")
    public void logoutBaglantisiGorunur() {
        world().assertLogoutLinkVisible();
    }

    /** Menude Signup / Login baglantisinin gorundugunu dogrular. */
    @Step("Menude Signup Login baglantisi gorunur")
    public void signupLoginBaglantisiGorunur() {
        world().assertSignupLoginLinkVisible();
    }

    /** Menude Logged in as yazisinin olmadigini dogrular. */
    @Step("Menude Logged in as yazisi gorunmez")
    public void kullaniciAdiMenudeGorunmez() {
        world().assertLoggedInUsernameHidden();
    }

    /** Oturumun acik olmadigini dogrular. */
    @Step("Kullanici giris yapmamis durumdadir")
    public void kullaniciGirisYapmamistir() {
        world().assertNotLoggedIn();
    }
}
