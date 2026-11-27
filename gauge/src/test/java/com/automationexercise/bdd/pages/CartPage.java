package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class CartPage {
    public static final By CART_TABLE = By.id("cart_info_table");
    public static final By CART_ROWS = By.cssSelector("#cart_info_table tbody tr");
    public static final By CHECKOUT_BUTTON = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    public static final By CHECKOUT_PROMPT = By.xpath("//div[contains(@class,'modal-body')]//p[contains(., 'Register / Login account to proceed on checkout')]");
    public static final By PROMPT_LOGIN_LINK = By.cssSelector(".modal-content a[href='/login']");

    // Sepet satiri urun numarasina baglidir: #product-1 .cart_price p gibi.
    public static By cartCell(int id, String cell) { return By.cssSelector("#product-" + id + " " + cell); }
}
