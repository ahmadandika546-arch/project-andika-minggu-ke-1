package com.juaracoding;

import java.util.Scanner;

public class EcommerceOrderTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("      TOKOMURAH E-COMMERCE QA CHECKOUT VALIDATOR ");
        System.out.println("          JuaraCoding SQA Bootcamp 2026          ");
        System.out.println("=================================================");

        // 1. Input Informasi Pesanan
        System.out.print("1. Masukkan Order ID (misal: ORD-2026-9901) : ");
        String orderId = scanner.nextLine();

        System.out.print("2. Masukkan Nama Produk                     : ");
        String productName = scanner.nextLine();

        System.out.print("3. Masukkan Harga Satuan Produk (IDR)        : ");
        double unitPrice = scanner.nextDouble();

        System.out.print("4. Masukkan Jumlah Kuantitas Barang (Qty)    : ");
        int quantity = scanner.nextInt();

        System.out.print("5. Masukkan Persentase Voucher Diskon (%)    : ");
        double discountPercent = scanner.nextDouble();

        System.out.print("6. Masukkan Ongkos Kirim Dasar (IDR)        : ");
        double shippingFee = scanner.nextDouble();

        // 2. Kalkulasi Bisnis E-Commerce
        double subtotal = unitPrice * quantity;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double priceAfterDiscount = subtotal - discountAmount;

        // Gratis ongkir jika belanja bersih >= Rp 500.000
        boolean isFreeShipping = priceAfterDiscount >= 500_000;
        double finalShippingFee = isFreeShipping ? 0.0 : shippingFee;

        // Pajak PPN 11% dari harga setelah diskon
        final double VAT_RATE = 0.11;
        double taxAmount = priceAfterDiscount * VAT_RATE;

        // Total Tagihan Akhir
        double grandTotal = priceAfterDiscount + finalShippingFee + taxAmount;

        // 3. Tampilkan Ringkasan Invoice Uji
        System.out.println("\n=================================================");
        System.out.println("           RINGKASAN ORDER & ASSERTION           ");
        System.out.println("=================================================");
        System.out.println("ID Pesanan     : " + orderId);
        System.out.println("Produk         : " + productName + " (x" + quantity + ")");
        System.out.println("Subtotal Barang: Rp " + String.format("%,.2f", subtotal));
        System.out.println(
                "Diskon Promo   : Rp " + String.format("%,.2f", discountAmount) + " (" + discountPercent + "%)");
        System.out.println("Setelah Diskon : Rp " + String.format("%,.2f", priceAfterDiscount));
        System.out.println("Ongkir         : Rp " + String.format("%,.2f", finalShippingFee)
                + (isFreeShipping ? " [PROMO FREE ONGKIR]" : ""));
        System.out.println("PPN 11%        : Rp " + String.format("%,.2f", taxAmount));
        System.out.println("-------------------------------------------------");
        System.out.println("GRAND TOTAL    : Rp " + String.format("%,.2f", grandTotal));
        System.out.println("Status Verifikasi: DATA_VALID [READY FOR PAYMENT]");
        System.out.println("=================================================");

        scanner.close();
    }
}