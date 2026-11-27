package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class LoginPage {
    public static final By LOGIN_HEADING = By.cssSelector(".login-form h2");
    public static final By LOGIN_EMAIL = By.cssSelector("[data-qa='login-email']");
    public static final By LOGIN_PASSWORD = By.cssSelector("[data-qa='login-password']");
    public static final By LOGIN_BUTTON = By.cssSelector("[data-qa='login-button']");
    public static final By LOGIN_ERROR = By.cssSelector(".login-form form p");

    public static final By SIGNUP_NAME = By.cssSelector("[data-qa='signup-name']");
    public static final By SIGNUP_EMAIL = By.cssSelector("[data-qa='signup-email']");
    public static final By SIGNUP_BUTTON = By.cssSelector("[data-qa='signup-button']");
    public static final By SIGNUP_ERROR = By.cssSelector(".signup-form form p");
}
