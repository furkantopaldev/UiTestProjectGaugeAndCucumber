package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class OrderPlacedPage {
    public static final By ORDER_PLACED_TITLE = By.xpath("//b[normalize-space()='Order Placed!']");
    public static final By ORDER_CONFIRMATION = By.xpath("//p[contains(normalize-space(.), 'Your order has been confirmed')]");
    public static final By DOWNLOAD_INVOICE = By.cssSelector("a[href^='/download_invoice']");
}
