package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Buton ve baglantilara basma adimlari (Continue, Logout, Delete Account, Add to cart, Proceed To Checkout).
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class ButonAdimlari extends AdimTabani {

    /** Hesap olusturuldu sayfasindaki Continue butonuna basar. */
    @Step("Continue butonuna basilir")
    public void continueButonunaBasilir() {
        world().continueToHome();
    }

    /** Menudeki Logout baglantisina basar. */
    @Step("Logout baglantisina basilir")
    public void logoutBaglantisinaBasilir() {
        world().logout();
    }

    /** Menudeki Delete Account baglantisina basar. */
    @Step("Hesap silinir")
    public void hesapSilinir() {
        world().deleteAccount();
    }

    /** Urun kartinin uzerine gelip Add to cart butonuna basar, Added penceresinden sepete gider. */
    @Step("<id> numarali urun sepete eklenir ve sepete gidilir")
    public void urunSepeteEklenipSepeteGidilir(String id) {
        world().addProductToCart(Integer.parseInt(id));
        world().goToCartFromModal();
    }

    /** Sepette Proceed To Checkout butonuna basar. */
    @Step("Proceed To Checkout butonuna misafir olarak basilir")
    public void odemeButonunaMisafirOlarakBasilir() {
        world().proceedToCheckoutAsGuest();
    }

    /** Sepette Proceed To Checkout butonuna basar (giris yapmis kullanici). */
    @Step("Proceed To Checkout butonuna basilir")
    public void odemeButonunaBasilir() {
        world().proceedToCheckout();
    }

    /** Place Order butonuna basar ve odeme sayfasinin acilmasini bekler. */
    @Step("Place Order butonuna basilir")
    public void placeOrderButonunaBasilir() {
        world().placeOrder();
    }
}
