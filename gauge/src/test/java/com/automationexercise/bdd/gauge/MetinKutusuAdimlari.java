package com.automationexercise.bdd.gauge;

import com.thoughtworks.gauge.Step;

/**
 * Metin kutularina yazma ve form doldurma adimlari (kayit, giris, arama).
 * Her metot, concept dosyasindaki (genel-adimlar.cpt) bir yildizli satirin calisan karsiligidir;
 * gercek is BddWorld'dedir, burada yalnizca cagrilir.
 */
public class MetinKutusuAdimlari extends AdimTabani {

    /** Yeni kayit bolumundeki ad ve e-posta kutularini doldurup Signup butonuna basar. */
    @Step("Kayit formuna <ad> adi ve <eposta> e-postasi yazilip Signup butonuna basilir")
    public void kayitFormuBaslatilir(String ad, String eposta) {
        world().startSignup(ad, eposta);
    }

    /** Hesap bilgileri formunun butun alanlarini doldurup Create Account butonuna basar. */
    @Step("Hesap bilgileri formu doldurulup Create Account butonuna basilir")
    public void hesapFormuDoldurulur() {
        world().createAccount();
    }

    /** Kayitli kullanicinin ad ve e-postasini kayit kutularina yazip Signup butonuna basar. */
    @Step("Kayitli kullanicinin adi ve e-postasi kayit formuna yazilip Signup butonuna basilir")
    public void mevcutKullaniciIleTekrarKayitDenenir() {
        world().signUpWithExistingEmail();
    }

    /** Giris kutularina kayitli e-posta ve sifreyi yazip Login butonuna basar. */
    @Step("Kayitli e-posta ve sifre yazilip Login butonuna basilir")
    public void kayitliBilgilerleGirisYapilir() {
        world().loginWithRegisteredCredentials();
    }

    /** Kayitli e-posta ve verilen sifreyi giris kutularina yazip Login butonuna basar. */
    @Step("Kayitli e-posta ve <sifre> sifresi yazilip Login butonuna basilir")
    public void kayitliEpostaIleGirisYapilir(String sifre) {
        world().loginWithRegisteredEmail(sifre);
    }

    /** Kayitsiz bir e-posta ve verilen sifreyi giris kutularina yazip Login butonuna basar. */
    @Step("Kayitsiz e-posta ve <sifre> sifresi yazilip Login butonuna basilir")
    public void kayitsizEpostaIleGirisYapilir(String sifre) {
        world().loginWithUnregisteredEmail(sifre);
    }

    /** Giris formunu verilen degerlerle gonderir; (bos) denen kutuya hic yazmaz. */
    @Step("Giris formuna <eposta> e-postasi ve <sifre> sifresi yazilip Login butonuna basilir; bos verilen alan bos birakilir")
    public void girisFormuGonderilir(String eposta, String sifre) {
        world().submitLoginForm(eposta, sifre);
    }

    /** Arama kutusuna terimi yazar, arama butonuna basar ve sonuclarin gelmesini bekler. */
    @Step("Arama kutusuna <terim> yazilip arama yapilir")
    public void urunAranir(String terim) {
        world().typeSearchTerm(terim);
        world().waitForSearchResults();
    }

    /** Checkout sayfasindaki siparis notu kutusuna yazar. */
    @Step("Siparis notu olarak <metin> yazilir")
    public void siparisNotuYazilir(String metin) {
        world().writeOrderComment(metin);
    }

    /** Odeme sayfasindaki kart kutularini doldurup Pay and Confirm Order butonuna basar. */
    @Step("Kart sahibi <ad> kart no <numara> cvc <cvc> ay <ay> yil <yil> yazilip Pay and Confirm Order butonuna basilir")
    public void kartBilgileriGirilipOdemeOnaylanir(String ad, String numara, String cvc, String ay, String yil) {
        world().payWithCard(ad, numara, cvc, ay, yil);
    }
}
