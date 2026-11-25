package com.automationexercise.bdd.pages;

import org.openqa.selenium.By;

/** Yalnizca locator'lar; islemler BddWorld icindedir. */
public final class ProductsPage {
    public static final By SEARCH_INPUT = By.id("search_product");
    public static final By SEARCH_BUTTON = By.id("submit_search");
    public static final By ALL_PRODUCTS_TITLE = By.xpath("//h2[normalize-space()='All Products']");
    public static final By SEARCHED_PRODUCTS_TITLE = By.xpath("//h2[normalize-space()='Searched Products']");
    public static final By PRODUCT_NAMES = By.cssSelector(".product-image-wrapper .productinfo p");
    public static final By ADDED_MODAL_TITLE = By.xpath("//div[contains(@class,'modal-content')]//h4[normalize-space()='Added!']");
    public static final By ADDED_MODAL_VIEW_CART = By.cssSelector(".modal-content a[href='/view_cart']");

    // Her urunde iki "Add to cart" butonu var: kartin kendisi ve uzerine gelince acilan katman.
    public static By cardAddButton(int id) { return By.cssSelector(".productinfo a.add-to-cart[data-product-id='" + id + "']"); }
    public static By overlayAddButton(int id) { return By.cssSelector(".product-overlay a.add-to-cart[data-product-id='" + id + "']"); }
}
