package com.juaracoding.oop;

public class LoginPage {
    // 1. Enkapsulasi: Locator disembunyikan (private)
    private String usernameLocator = "#txt-username";
    private String passwordLocator = "#txt-password";
    private String loginButtonLocator = "#txt-login";

    // 2. Public Methods: Hanya mengekspos aksi bisnis yang valid
    public void inputUsername(String username) {
        if (username == null || username.isBlank()) {
            System.out.println("[WARN] Input username kosong!");
        }
        System.out.println("Mengetik username: " + username + "pada" + usernameLocator);
    }

    public void inputPassword(String password) {
        System.out.println("Mengetik password: " + password + "pada" + passwordLocator);
    }

    public void clickLogin() {
        System.out.println("Mengklik tombol login pada " + loginButtonLocator);
    }
}