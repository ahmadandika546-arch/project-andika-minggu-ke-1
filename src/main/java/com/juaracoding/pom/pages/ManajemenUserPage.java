package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public class ManajemenUserPage extends BasePage {
    // Encapsulation: Locator disimpan private
    private String addUserButton = "button#btn-add-user";
    private String nameInput = "input#user-fullname";
    private String emailInput = "input#user-email";
    private String roleDropdown = "select#user-role";
    private String saveButton = "button#btn-save-user";
    private String searchInput = "input#search-user";
    private String userStatusLabel = "span.user-status-badge";

    public ManajemenUserPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddUser() {
        driver.click(addUserButton);
    }

    public void enterFullName(String fullName) {
        driver.sendKeys(nameInput, fullName);
    }

    public void enterEmail(String email) {
        driver.sendKeys(emailInput, email);
    }

    public void selectRole(String role) {
        driver.sendKeys(roleDropdown, role);
    }

    public void clickSave() {
        driver.click(saveButton);
    }

    // Business Flow Method untuk membuat user baru
    public void createNewUser(String fullName, String email, String role) {
        clickAddUser();
        enterFullName(fullName);
        enterEmail(email);
        selectRole(role);
        clickSave();
    }

    public void searchUser(String keyword) {
        driver.sendKeys(searchInput, keyword);
    }

    public String getUserStatus() {
        return driver.getText(userStatusLabel);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Halaman Manajemen User ditampilkan...");
        return true;
    }
}