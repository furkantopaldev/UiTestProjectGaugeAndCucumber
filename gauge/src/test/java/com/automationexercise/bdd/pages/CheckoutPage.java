package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class CheckoutPage {
    public static final By ADDRESS_DELIVERY = By.cssSelector("#address_delivery");
    public static final By ADDRESS_INVOICE = By.cssSelector("#address_invoice");
    public static final By ORDER_COMMENT = By.cssSelector("textarea[name='message']");
    public static final By PLACE_ORDER_BUTTON = By.cssSelector("a[href='/payment']");
}
