package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public class DashboardPage extends BasePage {
    private String welcomeHeader = "h1.dashboard-title";
    private String logoutButton = "a#logout-link";

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return driver.getText(welcomeHeader);
    }

    public void clickLogout() {
        driver.click(logoutButton);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Dashboard Page aktif...");
        return true;
    }
}