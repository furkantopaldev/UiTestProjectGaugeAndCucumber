package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class SignupPage {
    public static final By GENDER_MR = By.cssSelector("#id_gender1");
    public static final By PASSWORD = By.cssSelector("[data-qa='password']");
    public static final By DAYS = By.cssSelector("[data-qa='days']");
    public static final By MONTHS = By.cssSelector("[data-qa='months']");
    public static final By YEARS = By.cssSelector("[data-qa='years']");
    public static final By FIRST_NAME = By.cssSelector("[data-qa='first_name']");
    public static final By LAST_NAME = By.cssSelector("[data-qa='last_name']");
    public static final By ADDRESS = By.cssSelector("[data-qa='address']");
    public static final By COUNTRY = By.cssSelector("[data-qa='country']");
    public static final By STATE = By.cssSelector("[data-qa='state']");
    public static final By CITY = By.cssSelector("[data-qa='city']");
    public static final By ZIPCODE = By.cssSelector("[data-qa='zipcode']");
    public static final By MOBILE = By.cssSelector("[data-qa='mobile_number']");
    public static final By CREATE_ACCOUNT = By.cssSelector("[data-qa='create-account']");
}
