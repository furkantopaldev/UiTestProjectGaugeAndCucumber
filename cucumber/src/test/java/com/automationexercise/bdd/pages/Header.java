package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class Header {
    public static final By LOGOUT_LINK = By.cssSelector("a[href='/logout']");
    public static final By DELETE_ACCOUNT_LINK = By.cssSelector("a[href='/delete_account']");
    public static final By LOGGED_IN_USERNAME = By.xpath("//a[contains(., 'Logged in as')]/b");
}
