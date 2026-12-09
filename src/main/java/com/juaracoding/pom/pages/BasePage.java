package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public abstract boolean isDisplayed();
}