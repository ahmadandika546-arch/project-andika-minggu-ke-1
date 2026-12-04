package com.juaracoding;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Day4 {
    public static void main(String[] args) throws InterruptedException {
        // =================================================================
        // 2. Parsing Tanggal UI Lokal & Validasi Masa Berlaku (Expiry Date)
        // =================================================================
        String voucherExpiryText = "15-12-2026"; // Format: dd-MM-yyyy

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate expiryDate = LocalDate.parse(voucherExpiryText, formatter);
        LocalDate today = LocalDate.now(); // Misal: 2026-10-08

        System.out.println("Tanggal Hari Ini     : " + today);
        System.out.println("Masa Berlaku Voucher : " + expiryDate);

        // Validasi Expiry
        if (today.isBefore(expiryDate) || today.isEqual(expiryDate)) {
            long remainingDays = ChronoUnit.DAYS.between(today, expiryDate);
            System.out.println("Status Voucher       : [VALID] Sisa masa aktif: " + remainingDays + " hari.");
        } else {
            System.out.println("Status Voucher       : [EXPIRED] Voucher sudah kedaluwarsa!");
        }

        System.out.println();

        // =================================================================
        // 3. Mengukur Durasi Eksekusi & Toleransi Waktu Uji (SLA Assertion)
        // =================================================================
        Instant startTime = Instant.now();

        // Simulasi Eksekusi Test Step Otomasi
        System.out.println("[RUNNING] Mengirim API Request & Menunggu Response...");
        Thread.sleep(850); // Simulasi delay 850 ms

        Instant endTime = Instant.now();

        Duration executionDuration = Duration.between(startTime, endTime);
        long elapsedMillis = executionDuration.toMillis();

        System.out.println("Durasi Eksekusi: " + elapsedMillis + " ms");

        // SLA Assertion: Maksimal 1000 ms
        if (elapsedMillis <= 1000) {
            System.out.println("SLA Performance Check: [PASS] Waktu respons memenuhi SLA (< 1000ms).");
        } else {
            System.out.println("SLA Performance Check: [FAIL] SLA Breach! Waktu respons melampaui batas.");
        }
    }
}