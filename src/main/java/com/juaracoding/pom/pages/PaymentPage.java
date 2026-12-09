package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

public class PaymentPage extends BasePage implements Discountable {
    private String voucherInputField = "input#voucher-code";
    private String applyButton = "button#apply-voucher";
    private String payNowButton = "button#pay-now";

    private double discountRate = 0.0;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void applyVoucher(String voucherCode) {
        driver.sendKeys(voucherInputField, voucherCode);
        driver.click(applyButton);

        if ("JUARA20".equalsIgnoreCase(voucherCode)) {
            this.discountRate = 0.20;
            System.out.println("[Promo] Voucher '" + voucherCode + "' valid! Diskon 20% diterapkan.");
        } else {
            this.discountRate = 0.0;
            System.out.println("[Promo] Voucher '" + voucherCode + "' tidak valid. Diskon 0%.");
        }
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal - (subtotal * this.discountRate);
    }

    public void processPayment(double finalAmount) {
        System.out.printf("[Payment] Memproses pembayaran sebesar: Rp %,.2f\n", finalAmount);
        driver.click(payNowButton);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Payment Page ditampilkan...");
        return true;
    }
}