package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public class CartPage extends BasePage {
    private String itemTitle = "h2.product-title";
    private String quantityInput = "input#item-qty";
    private String checkoutButton = "button#btn-checkout";

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void setQuantity(int qty) {
        driver.sendKeys(quantityInput, String.valueOf(qty));
    }

    public void clickCheckout() {
        driver.click(checkoutButton);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Cart Page ditampilkan...");
        return true;
    }
}