package com.juaracoding.test;

import com.juaracoding.oop.BaseTest;

public class LoginTest extends BaseTest {

    public LoginTest() {
        super("Chrome", "https://app.juaracoding.com/login");
    }

    public void TesValidLogin() {
        setUp();
        System.out.println("[TEST EXECUTION] Menjalankan langkah login valid//.");
        System.out.println("[ASSERTION] Verifikasi dashboard URL tervalidasi PASS.");
        tearDown(); // Mewarisi method tearDown dari BaseTes

    }

    public static void main(String[] args) {

        LoginTest loginTest = new LoginTest();
        loginTest.TesValidLogin();

    }

}
