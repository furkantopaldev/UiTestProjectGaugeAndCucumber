package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class PaymentPage {
    public static final By CARD_NAME = By.cssSelector("[data-qa='name-on-card']");
    public static final By CARD_NUMBER = By.cssSelector("[data-qa='card-number']");
    public static final By CARD_CVC = By.cssSelector("[data-qa='cvc']");
    public static final By CARD_EXPIRY_MONTH = By.cssSelector("[data-qa='expiry-month']");
    public static final By CARD_EXPIRY_YEAR = By.cssSelector("[data-qa='expiry-year']");
    public static final By PAY_BUTTON = By.cssSelector("[data-qa='pay-button']");
}
