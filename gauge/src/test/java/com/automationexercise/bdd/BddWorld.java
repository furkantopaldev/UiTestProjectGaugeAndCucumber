package com.automationexercise.bdd;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.automationexercise.bdd.pages.AccountCreatedPage.*;
import static com.automationexercise.bdd.pages.AccountDeletedPage.*;
import static com.automationexercise.bdd.pages.CartPage.*;
import static com.automationexercise.bdd.pages.Header.*;
import static com.automationexercise.bdd.pages.HomePage.*;
import static com.automationexercise.bdd.pages.LoginPage.*;
import static com.automationexercise.bdd.pages.ProductsPage.*;
import static com.automationexercise.bdd.pages.SignupPage.*;
import static com.automationexercise.bdd.pages.CheckoutPage.*;
import static com.automationexercise.bdd.pages.OrderPlacedPage.*;
import static com.automationexercise.bdd.pages.PaymentPage.*;


/**
 * BDD senaryolarinin ortak "dunyasi": hem Gauge hem Cucumber adimlari bu siniftaki metotlari cagirir.
 * Bu klasor kendi basina calisir: tarayici acma, tiklama, yazma, bekleme ve kosullarin hepsi burada;
 * sayfa siniflari (bdd/pages) yalnizca locator tutar.
 * Ayarlar: -Dbase.url=https://... (varsayilan site adresi), -Dheadless=true (tarayici penceresiz).
 */
public final class BddWorld {

    private static final String BASE_URL = System.getProperty("base.url", "https://automationexercise.com");
    private static final ThreadLocal<BddWorld> CURRENT = new ThreadLocal<>();

    private record User(String name, String email, String password) { }

    private final WebDriver driver;
    private User registeredUser;
    private User pendingUser;
    private String deletedTitle;
    private List<String> results;

    private BddWorld(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------------------------------ yasam dongusu

    /** Her senaryo temiz bir tarayiciyla baslar; reklam adresleri engellenir (tiklamayi bozuyorlar). */
    public static BddWorld start() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--disable-notifications");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        options.setExperimentalOption("prefs", Map.of("credentials_enable_service", false, "profile.password_manager_enabled", false));
        ChromeDriver driver = new ChromeDriver(options);
        driver.executeCdpCommand("Network.enable", Map.of());
        driver.executeCdpCommand("Network.setBlockedURLs", Map.of("urls",
                List.of("*googlesyndication.com*", "*doubleclick.net*", "*googleadservices.com*", "*adservice.google.*", "*pagead*")));
        driver.get(BASE_URL);
        BddWorld world = new BddWorld(driver);
        CURRENT.set(world);
        return world;
    }

    public static BddWorld current() {
        BddWorld world = CURRENT.get();
        if (world == null) {
            throw new IllegalStateException("Senaryo baslamadi: BddWorld.start() cagrilmamis.");
        }
        return world;
    }

    public void end(boolean failed, String scenarioName) {
        try {
            if (failed) {
                System.err.println("[BASARISIZ] BDD senaryosu: " + scenarioName + " | URL: " + driver.getCurrentUrl());
                Files.createDirectories(Paths.get("target", "screenshots"));
                Files.write(Paths.get("target", "screenshots", scenarioName.replaceAll("[^A-Za-z0-9_-]", "_") + "_" + System.currentTimeMillis() + ".png"),
                        ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            }
            cleanUpUser();
        } catch (Exception e) {
            System.err.println("Temizlik adimi basarisiz: " + e.getMessage());
        } finally {
            driver.quit();
            CURRENT.remove();
        }
    }

    /** Test hesabini siler: oturum kapaliysa once giris yapar. */
    private void cleanUpUser() {
        User user = registeredUser;
        registeredUser = null;
        if (user == null) {
            return;
        }
        if (driver.findElements(DELETE_ACCOUNT_LINK).isEmpty()) {
            driver.get(BASE_URL + "/login");
            login(user.email(), user.password());
        }
        click(DELETE_ACCOUNT_LINK);
    }

    // ------------------------------------------------------------ temel islemler: bekleme, tiklama, yazma

    /** 10 saniyeye kadar bekler; olmazsa nerede ve neden takildigini mesaja yazar ("heavy load" ise ortam sorunu der). */
        /** 10 saniyeye kadar bekler; olmazsa nerede ve neden takildigini mesaja yazar ("heavy load" ise ortam sorunu der). */
    private <T> T until(ExpectedCondition<T> condition) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10)).until(condition);
        } catch (TimeoutException e) {
            String heavy = driver.getPageSource().contains("heavy load") ? " | ORTAM SORUNU: site 'heavy load' sayfasi donduruyor, test kodu degil" : "";
            throw new TimeoutException("10 saniye icinde kosul saglanmadi | URL: " + driver.getCurrentUrl() + " | Sayfa basligi: " + driver.getTitle() + heavy + agIzi(), e);
        }
    }

    /** Zaman asiminda: sepete ekle istegi gitmis mi, pencere elementi nasil? (teshis amacli) */
    private String agIzi() {
        try {
            Object r = ((JavascriptExecutor) driver).executeScript(
                    "var e = performance.getEntriesByType('resource').filter(x => x.name.includes('add_to_cart'))"
                            + ".map(x => x.name.split('/').slice(-2).join('/') + ' ' + Math.round(x.duration) + 'ms status=' + (x.responseStatus || '?'));"
                            + "var m = document.querySelector('#cartModal');"
                            + "return 'add_to_cart istekleri: ' + (e.length ? e.join(', ') : 'YOK') + ' | pencere: ' + (m ? m.className : 'yok');");
            return " | " + r;
        } catch (Exception ex) {
            return "";
        }
    }

    private WebElement visible(By by) {
        return until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    private boolean gone(By by) {
        return until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    private void click(By by) {
        until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    private void type(By by, String text) {
        WebElement element = visible(by);
        element.clear();
        element.sendKeys(text);
    }

    private String text(By by) {
        return visible(by).getText();
    }

    private void select(By by, String visibleText) {
        new Select(visible(by)).selectByVisibleText(visibleText);
    }

    private void login(String email, String password) {
        type(LOGIN_EMAIL, email);
        type(LOGIN_PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    private boolean valueMissing(By by) {
        return Boolean.TRUE.equals(((JavascriptExecutor) driver).executeScript("return arguments[0].validity.valueMissing;", visible(by)));
    }

    private List<String> productNames() {
        return driver.findElements(PRODUCT_NAMES).stream().map(e -> e.getText().trim()).collect(Collectors.toList());
    }

    /** Tablo/Gauge degerleri: "(bos)" bos metindir; Gauge'da < ve > yerine &lt; ve &gt; yazilir. */
    private static String blank(String value) {
        return "(bos)".equals(value) ? "" : value;
    }

    private static String unescape(String value) {
        return value.replace("&gt;", ">").replace("&lt;", "<");
    }

    private static boolean yes(String value) {
        if (!"evet".equalsIgnoreCase(value) && !"hayir".equalsIgnoreCase(value)) {
            throw new IllegalArgumentException("Beklenen deger 'evet' ya da 'hayir' olmali, gelen: " + value);
        }
        return "evet".equalsIgnoreCase(value);
    }

    // ------------------------------------------------------------ ana sayfa, giris sayfasi

    public void assertHomePageOpened() {
        Assert.assertEquals(driver.getTitle(), "Automation Exercise", "Ana sayfa basligi");
        visible(LOGO);
    }

    public void openHomePage() {
        driver.get(BASE_URL);
    }

    public void openLoginPage() {
        click(SIGNUP_LOGIN_LINK);
        until(ExpectedConditions.urlContains("/login"));
    }

    public void assertLoginFormDisplayed() {
        visible(LOGIN_HEADING);
    }

    // ------------------------------------------------------------ kayit

    /** "benzersiz ..." ile baslayan ad ve e-posta her calistirmada yeni uretilir; digerleri aynen kullanilir. */
    public void startSignup(String name, String email) {
        long stamp = System.currentTimeMillis();
        String finalName = name.toLowerCase().startsWith("benzersiz") ? "tester" + stamp : name;
        String finalEmail = email.toLowerCase().startsWith("benzersiz") ? "bdd" + stamp + "@example.com" : email;
        pendingUser = new User(finalName, finalEmail, "test123test");
        type(SIGNUP_NAME, finalName);
        type(SIGNUP_EMAIL, finalEmail);
        click(SIGNUP_BUTTON);
        visible(PASSWORD);
    }

    public void createAccount() {
        click(GENDER_MR);
        type(PASSWORD, pendingUser.password());
        select(DAYS, "15");
        select(MONTHS, "May");
        select(YEARS, "1995");
        type(FIRST_NAME, "Test");
        type(LAST_NAME, "User");
        type(ADDRESS, "Test Sk. No:1");
        select(COUNTRY, "India");
        type(STATE, "Test State");
        type(CITY, "Istanbul");
        type(ZIPCODE, "34000");
        type(MOBILE, "5551234567");
        click(CREATE_ACCOUNT);
        registeredUser = pendingUser;   // hesap olustu: senaryo ortada patlasa bile temizlik silsin
    }

    public void assertAccountCreatedTitle(String expected) {
        Assert.assertTrue(text(ACCOUNT_CREATED_TITLE).equalsIgnoreCase(expected), "Hesap olusturuldu basligi: " + expected);
    }

    public void continueToHome() {
        click(CONTINUE_BUTTON);
    }

    public void deleteAccount() {
        click(DELETE_ACCOUNT_LINK);
        deletedTitle = text(ACCOUNT_DELETED_TITLE);
        registeredUser = null;
    }

    public void assertAccountDeletedTitle(String expected) {
        Assert.assertTrue(deletedTitle.equalsIgnoreCase(expected), "Hesap silindi basligi: " + expected);
    }

    public void signUpWithExistingEmail() {
        type(SIGNUP_NAME, registeredUser.name());
        type(SIGNUP_EMAIL, registeredUser.email());
        click(SIGNUP_BUTTON);
    }

    public void assertSignupError(String expected) {
        Assert.assertEquals(text(SIGNUP_ERROR), expected, "Kayit hata mesaji");
    }

    // ------------------------------------------------------------ giris ve cikis

    public void loginWithRegisteredCredentials() {
        login(registeredUser.email(), registeredUser.password());
    }

    public void loginWithRegisteredEmail(String password) {
        login(registeredUser.email(), password);
    }

    public void loginWithUnregisteredEmail(String password) {
        login("nouser" + System.currentTimeMillis() + "@example.com", password);
    }

    /** Bos birakilan alana yazilmaz; tarayicinin zorunlu alan kontrolu devreye girer. */
    public void submitLoginForm(String email, String password) {
        if (!blank(email).isEmpty()) {
            type(LOGIN_EMAIL, email);
        }
        if (!blank(password).isEmpty()) {
            type(LOGIN_PASSWORD, password);
        }
        click(LOGIN_BUTTON);
    }

    public void assertEmailFieldMissing(String state) {
        Assert.assertEquals(valueMissing(LOGIN_EMAIL), yes(state), "E-posta alani zorunlu alan durumu");
    }

    public void assertPasswordFieldMissing(String state) {
        Assert.assertEquals(valueMissing(LOGIN_PASSWORD), yes(state), "Sifre alani zorunlu alan durumu");
    }

    public void assertStillOnLoginPage() {
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/login"), "Adres /login olarak kalmali");
    }

    public void assertLoginErrorHidden() {
        Assert.assertTrue(gone(LOGIN_ERROR), "Giris hata mesaji gorunmemeli");
    }

    public void assertLoginError(String expected) {
        Assert.assertEquals(text(LOGIN_ERROR), expected, "Giris hata mesaji");
    }

    public void assertNotLoggedIn() {
        Assert.assertTrue(driver.findElements(DELETE_ACCOUNT_LINK).isEmpty(), "Kullanici giris yapmis gorunmemeli");
    }

    public void assertLoggedInUsername() {
        Assert.assertEquals(text(LOGGED_IN_USERNAME), pendingUser.name(), "Menudeki kullanici adi");
    }

    public void assertLogoutLinkVisible() {
        visible(LOGOUT_LINK);
    }

    public void assertSignupLoginLinkVisible() {
        visible(SIGNUP_LOGIN_LINK);
    }

    public void assertLoggedInUsernameHidden() {
        Assert.assertTrue(gone(LOGGED_IN_USERNAME), "Logged in as yazisi gorunmemeli");
    }

    public void logout() {
        click(LOGOUT_LINK);
        until(ExpectedConditions.urlContains("/login"));
    }

    // ------------------------------------------------------------ urunler

    public void openProductsPage() {
        click(PRODUCTS_LINK);
        until(ExpectedConditions.urlContains("/products"));
        visible(SEARCH_INPUT);
    }

    public void assertAllProductsTitle() {
        visible(ALL_PRODUCTS_TITLE);
    }

    public void assertMoreThanOneProduct() {
        Assert.assertTrue(productNames().size() > 1, "Urun listesi birden fazla urun icermeli");
    }

    public void assertProductListed(String productName) {
        Assert.assertTrue(productNames().contains(productName), "Listede '" + productName + "' urunu bulunmali");
    }

    public void typeSearchTerm(String term) {
        type(SEARCH_INPUT, term);
        click(SEARCH_BUTTON);
    }

    public void waitForSearchResults() {
        visible(SEARCHED_PRODUCTS_TITLE);
        results = productNames();
    }

    public void assertResultsNotEmpty() {
        Assert.assertFalse(results.isEmpty(), "Arama sonuc listesi bos olmamali");
    }

    public void assertAllResultsContain(String term) {
        List<String> unrelated = results.stream().filter(n -> !n.toLowerCase().contains(term.toLowerCase())).collect(Collectors.toList());
        Assert.assertTrue(unrelated.isEmpty(), "Aranan terimi icermeyen urunler var: " + unrelated);
    }

    public void assertResultsEmpty() {
        Assert.assertTrue(results.isEmpty(), "Arama sonuc listesi bos olmali, gelen: " + results);
    }

    // ------------------------------------------------------------ sepet ve odeme (karantina)

    /** Kullanici gibi: once kartin uzerine gelinir, sonra acilan katmandaki butona basilir. */
    public void addProductToCart(int productId) {
        new Actions(driver).moveToElement(visible(cardAddButton(productId))).perform();
        click(overlayAddButton(productId));
    }

    public void goToCartFromModal() {
        visible(ADDED_MODAL_TITLE);
        click(ADDED_MODAL_VIEW_CART);
        until(ExpectedConditions.urlContains("/view_cart"));
        visible(CART_TABLE);
    }

    public void assertCartRowCount(int expected) {
        Assert.assertEquals(driver.findElements(CART_ROWS).size(), expected, "Sepetteki urun satiri sayisi");
    }

    public void assertCartRow(int id, String name, String category, String price, String quantity, String total) {
        Assert.assertEquals(text(cartCell(id, ".cart_description h4 a")), unescape(name), "Sepetteki urun adi");
        Assert.assertEquals(text(cartCell(id, ".cart_description p")), unescape(category), "Sepetteki kategori");
        Assert.assertEquals(text(cartCell(id, ".cart_price p")), unescape(price), "Sepetteki birim fiyat");
        Assert.assertEquals(text(cartCell(id, ".cart_quantity button")), unescape(quantity), "Sepetteki adet");
        Assert.assertEquals(text(cartCell(id, ".cart_total_price")), unescape(total), "Sepetteki toplam");
    }

    public void proceedToCheckoutAsGuest() {
        click(CHECKOUT_BUTTON);
    }

    public void assertCheckoutPromptShown() {
        visible(CHECKOUT_PROMPT);
        visible(PROMPT_LOGIN_LINK);
    }

    public void assertStillOnCartPage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/view_cart"), "Misafir odeme sayfasina gecmemeli");
    }

     /** Giris yapmis kullanici: sepetten odeme adimina gecer. */
    public void proceedToCheckout() {
        click(CHECKOUT_BUTTON);
    }

    public void assertCheckoutPageOpened() {
        visible(ADDRESS_DELIVERY);
        visible(ADDRESS_INVOICE);
    }

    public void writeOrderComment(String text) {
        type(ORDER_COMMENT, text);
    }

    /** Place Order: odeme (Payment) sayfasina gecer ve kart alaninin gorunmesini bekler. */
    public void placeOrder() {
        click(PLACE_ORDER_BUTTON);
        until(ExpectedConditions.urlContains("/payment"));
        visible(CARD_NAME);
    }

    public void payWithCard(String name, String number, String cvc, String month, String year) {
        type(CARD_NAME, name);
        type(CARD_NUMBER, number);
        type(CARD_CVC, cvc);
        type(CARD_EXPIRY_MONTH, month);
        type(CARD_EXPIRY_YEAR, year);
        click(PAY_BUTTON);
    }

    public void assertOrderPlacedTitle(String expected) {
        Assert.assertTrue(text(ORDER_PLACED_TITLE).equalsIgnoreCase(expected), "Siparis basligi: " + expected);
    }

    public void assertOrderConfirmation(String expected) {
        Assert.assertTrue(text(ORDER_CONFIRMATION).contains(expected), "Siparis onay mesaji: " + expected);
    }

    public void assertInvoiceLinkVisible() {
        visible(DOWNLOAD_INVOICE);
    }

}
