package com.juaracoding.oop;

public class Day6 {
    public static void main(String[] args) {
        // 1. Membuat objek dari class LoginPage
        LoginPage loginPage = new LoginPage();

        // 2. Memanggil method-method yang sudah dibuat
        loginPage.inputUsername("admin");
        loginPage.inputPassword("Indonesia");
        loginPage.clickLogin();

        BaseTest baseTest = new BaseTest("crome", "https://app.juaracoding.com/login");
        baseTest.browserName = "firefox";
    }
}