package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class HomePage {
    public static final By LOGO = By.cssSelector(".logo img");
    public static final By SIGNUP_LOGIN_LINK = By.cssSelector("a[href='/login']");
    public static final By PRODUCTS_LINK = By.cssSelector("a[href='/products']");
}
