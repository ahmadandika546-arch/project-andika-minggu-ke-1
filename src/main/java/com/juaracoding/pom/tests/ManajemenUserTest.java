package com.juaracoding.pom.tests;

import com.juaracoding.pom.pages.LoginPage;
import com.juaracoding.pom.pages.ManajemenUserPage;

public class ManajemenUserTest extends BaseTest {
    public ManajemenUserTest() {
        super("CHROME", "https://bank.juaracoding.com/admin/users");
    }

    public void testCreateNewUser() {
        setUp();
        System.out.println(">> EKSEKUSI: TC-USR-01 (Tambah User Baru)");

        // 1. Login terlebih dahulu jika dibutuhkan oleh alur sistem
        LoginPage loginPage = new LoginPage(driver);
        loginPage.performLogin("admin@bank.com", "Admin@2026");

        // 2. Masuk ke Manajemen User & buat user baru
        ManajemenUserPage userPage = new ManajemenUserPage(driver);
        boolean isPageReady = userPage.isDisplayed();

        userPage.createNewUser("Budi Santoso", "budi.santoso@bank.com", "QA Engineer");
        userPage.searchUser("budi.santoso@bank.com");

        // 3. Assertion Verifikasi
        String statusText = userPage.getUserStatus();
        boolean isPass = isPageReady && statusText != null && !statusText.isEmpty();

        recordTestResult(isPass, "TC-USR-01", "Create & Search User Test");
        tearDown();
    }

    public static void main(String[] args) {
        ManajemenUserTest userTest = new ManajemenUserTest();
        userTest.testCreateNewUser();
        BaseTest.printSuiteExecutionReport();
    }
}