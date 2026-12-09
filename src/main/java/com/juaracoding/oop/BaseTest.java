package com.juaracoding.oop;

// Superclass: BaseTest
public class BaseTest {
    protected String environmentUrl;
    protected String browserName;

    public BaseTest(String browserName, String environmentUrl) {
        this.browserName = browserName;
        this.environmentUrl = environmentUrl;
    }

    public void setUp() {
        MockWebDriver driver = new MockChromeDriver();
        driver.startBrowser();
        System.out.println("\n[SETUP] Membuka browser: " + this.browserName);
        System.out.println("[SETUP] Navigasi ke URL : " + this.environmentUrl);
    }

    public void tearDown() {
        System.out.println("[TEARDOWN] Mengambil screenshot & menutup browser: " +
                this.browserName);

    }
}
