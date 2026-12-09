package com.juaracoding.pom.pages;

public interface Discountable {
    void applyVoucher(String voucherCode);

    double calculateDiscount(double subtotal);
}