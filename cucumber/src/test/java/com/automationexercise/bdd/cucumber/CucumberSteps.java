package com.automationexercise.bdd.cucumber;

import com.automationexercise.bdd.BddWorld;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Cucumber is adimi eslemeleri. DOSYA OTOMATIK URETILIR (generator): her metot, .feature dosyalarindaki bir
 * is adiminin calisan karsiligidir; icindeki cagrilar ADIM-SOZLUGU.md'deki ayrintili adimlarla birebir aynidir.
 * Not: Cucumber ifadelerinde / ( ) { } karakterleri ozeldir; adim cumlelerinde kullanilmaz.
 */
public class CucumberSteps {

    private static BddWorld world() {
        return BddWorld.current();
    }

    @Given("Kullanici ana sayfayi acar")
    public void adim01() {
        world().assertHomePageOpened();
    }

    @Given("Kullanici Signup Login sayfasini acar")
    public void adim02() {
        world().openLoginPage();
        world().assertLoginFormDisplayed();
    }

    @When("Kullanici {string} adi ve {string} e-postasi ile kayit formunu baslatir")
    public void adim03(String ad, String eposta) {
        world().startSignup(ad, eposta);
    }

    @When("Hesap bilgileri formu doldurulup hesap olusturulur")
    public void adim04() {
        world().createAccount();
    }

    @Then("Hesap olusturuldu mesaji gorunur")
    public void adim05() {
        world().assertAccountCreatedTitle("Account Created!");
    }

    @When("Kullanici Continue butonuna basar")
    public void adim06() {
        world().continueToHome();
    }

    @Then("Menude giris yapan kullanicinin adi gorunur")
    public void adim07() {
        world().assertLoggedInUsername();
    }

    @When("Kullanici hesabini siler")
    public void adim08() {
        world().deleteAccount();
    }

    @Then("Hesap silindi mesaji gorunur")
    public void adim09() {
        world().assertAccountDeletedTitle("Account Deleted!");
    }

    @Given("Sistemde kayitli bir kullanici vardir ve oturum kapalidir")
    public void adim10() {
        world().assertHomePageOpened();
        world().openLoginPage();
        world().assertLoginFormDisplayed();
        world().startSignup("benzersiz bir ad", "benzersiz bir e-posta");
        world().createAccount();
        world().assertAccountCreatedTitle("Account Created!");
        world().continueToHome();
        world().assertLoggedInUsername();
        world().logout();
        world().assertSignupLoginLinkVisible();
    }

    @When("Kullanici kayitli kullanicinin adi ve e-postasi ile tekrar kayit olmayi dener")
    public void adim11() {
        world().signUpWithExistingEmail();
    }

    @Then("Kayit reddedilir ve {string} hata mesaji gorunur")
    public void adim12(String mesaj) {
        world().assertSignupError(mesaj);
        world().assertLoginFormDisplayed();
    }

    @When("Kullanici kayitli e-posta ve sifresiyle giris yapar")
    public void adim13() {
        world().openLoginPage();
        world().assertLoginFormDisplayed();
        world().loginWithRegisteredCredentials();
    }

    @Then("Kullanici ana sayfada giris yapmis olarak gorunur")
    public void adim14() {
        world().assertLoggedInUsername();
        world().assertLogoutLinkVisible();
    }

    @When("Kullanici kayitli e-posta ve {string} sifresiyle giris yapar")
    public void adim15(String sifre) {
        world().openLoginPage();
        world().assertLoginFormDisplayed();
        world().loginWithRegisteredEmail(sifre);
    }

    @Then("Giris reddedilir ve {string} hata mesaji gorunur")
    public void adim16(String mesaj) {
        world().assertLoginError(mesaj);
        world().assertStillOnLoginPage();
        world().assertNotLoggedIn();
    }

    @Then("Giris hata mesaji henuz gorunmez")
    public void adim17() {
        world().assertLoginErrorHidden();
    }

    @When("Kullanici kayitsiz bir e-posta ve {string} sifresiyle giris yapar")
    public void adim18(String sifre) {
        world().openLoginPage();
        world().assertLoginFormDisplayed();
        world().loginWithUnregisteredEmail(sifre);
    }

    @When("Kullanici giris formunu {string} e-postasi ve {string} sifresiyle gondermeyi dener")
    public void adim19(String eposta, String sifre) {
        world().submitLoginForm(eposta, sifre);
    }

    @Then("Giris formu gonderilmez ve e-posta alani {string} sifre alani {string} olarak isaretlenir")
    public void adim20(String eposta_eksik, String sifre_eksik) {
        world().assertEmailFieldMissing(eposta_eksik);
        world().assertPasswordFieldMissing(sifre_eksik);
        world().assertStillOnLoginPage();
        world().assertLoginErrorHidden();
    }

    @Given("Sistemde kayitli bir kullanici vardir ve giris yapmistir")
    public void adim21() {
        world().assertHomePageOpened();
        world().openLoginPage();
        world().assertLoginFormDisplayed();
        world().startSignup("benzersiz bir ad", "benzersiz bir e-posta");
        world().createAccount();
        world().assertAccountCreatedTitle("Account Created!");
        world().continueToHome();
        world().assertLoggedInUsername();
    }

    @When("Kullanici oturumu kapatir")
    public void adim22() {
        world().logout();
        world().assertLoginFormDisplayed();
    }

    @When("Cikis sonrasi giris izi kalmaz")
    public void adim23() {
        world().assertSignupLoginLinkVisible();
        world().assertLoggedInUsernameHidden();
        world().openHomePage();
        world().assertSignupLoginLinkVisible();
        world().assertNotLoggedIn();
    }

    @Given("Kullanici Products sayfasini acar")
    public void adim24() {
        world().openProductsPage();
        world().assertAllProductsTitle();
    }

    @Then("Urun listesi birden fazla urun icerir")
    public void adim25() {
        world().assertMoreThanOneProduct();
    }

    @Then("Listede {string} urunu bulunur")
    public void adim26(String urun) {
        world().assertProductListed(urun);
    }

    @When("Kullanici {string} terimini arar ve sonuclari bekler")
    public void adim27(String terim) {
        world().typeSearchTerm(terim);
        world().waitForSearchResults();
    }

    @Then("Arama sonuc listesi bos olur")
    public void adim28() {
        world().assertResultsEmpty();
    }

    @Then("Arama sonuclari bos degildir ve hepsi {string} terimini icerir")
    public void adim29(String terim) {
        world().assertResultsNotEmpty();
        world().assertAllResultsContain(terim);
    }

    @When("Kullanici {string} numarali urunu sepete ekleyip sepete gider")
    public void adim30(String id) {
        world().addProductToCart(Integer.parseInt(id));
        world().goToCartFromModal();
    }

    @Then("Sepette {string} urun satiri vardir")
    public void adim31(String adet) {
        world().assertCartRowCount(Integer.parseInt(adet));
    }

    @Then("{string} numarali urunun adi {string} kategorisi {string} fiyati {string} adedi {string} toplami {string} olarak gorunur")
    public void adim32(String id, String ad, String kategori, String fiyat, String adet, String toplam) {
        world().assertCartRow(Integer.parseInt(id), ad, kategori, fiyat, adet, toplam);
    }

    @When("Kullanici misafir olarak odemeye gecmeyi dener")
    public void adim33() {
        world().proceedToCheckoutAsGuest();
    }

    @Then("Odeme icin giris uyarisi gorunur")
    public void adim34() {
        world().assertCheckoutPromptShown();
    }

    @Then("Kullanici sepet sayfasinda kalir")
    public void adim35() {
        world().assertStillOnCartPage();
    }
}
