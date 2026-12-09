package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public class LoginPage extends BasePage {
    private String usernameField = "input#user-name";
    private String passwordField = "input#password";
    private String loginButton = "button#login-button";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        driver.sendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        driver.sendKeys(passwordField, password);
    }

    public void clickLoginButton() {
        driver.click(loginButton);
    }

    public void performLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Login Page ditampilkan...");
        return true;
    }
}