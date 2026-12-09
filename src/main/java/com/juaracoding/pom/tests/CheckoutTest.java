package com.juaracoding.pom.tests;

import com.juaracoding.pom.pages.CartPage;
import com.juaracoding.pom.pages.PaymentPage;

public class CheckoutTest extends BaseTest {
    public CheckoutTest() {
        super("CHROME", "https://shop.juaracoding.com/cart");
    }

    public void testCheckoutWithVoucher() {
        setUp();
        System.out.println(">> EKSEKUSI: TC-CHK-01 (E-Commerce Checkout & Voucher JUARA20)");

        // 1. Buka Cart Page -> Input kuantitas 2 -> Checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.isDisplayed();

        int qty = 2;
        double hargaSatuan = 500000.0;
        double subtotal = hargaSatuan * qty; // Rp 1.000.000

        cartPage.setQuantity(qty);
        cartPage.clickCheckout();

        // 2. Pindah ke Payment Page -> Terapkan voucher "JUARA20"
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.isDisplayed();
        paymentPage.applyVoucher("JUARA20");

        // 3. Verifikasi harga terpotong (Rp 1.000.000 - 20% = Rp 800.000)
        double expectedTotal = 800000.0;
        double actualTotal = paymentPage.calculateDiscount(subtotal);

        System.out.printf("[Verify] Subtotal Awal       : Rp %,.2f\n", subtotal);
        System.out.printf("[Verify] Total Setelah Diskon: Rp %,.2f\n", actualTotal);

        // 4. Klik bayar & cetak status [PASS]
        paymentPage.processPayment(actualTotal);

        boolean isPass = (actualTotal == expectedTotal);
        recordTestResult(isPass, "TC-CHK-01", "Checkout & Discount Voucher JUARA20");

        tearDown();
    }

    public static void main(String[] args) {
        CheckoutTest checkoutTest = new CheckoutTest();
        checkoutTest.testCheckoutWithVoucher();
        BaseTest.printSuiteExecutionReport();
    }
}