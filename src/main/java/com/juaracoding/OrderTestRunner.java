package com.juaracoding;

import java.util.Locale; // Import Locale untuk format angka ala Indonesia

/**
 * Main Execution Class: menjalankan suite pengujian order dan menampilkan
 * laporan.
 */
public class OrderTestRunner { // Class utama yang berisi method main (titik awal program)

    public static void main(String[] args) { // Method main: program mulai dijalankan dari sini
        Locale id = new Locale("id", "ID"); // Locale Indonesia untuk format angka di ringkasan

        // 1. Suite pengujian (array of OrderTestCase)
        OrderTestCase[] orderSuite = { // Array berisi semua objek skenario uji
                new OrderTestCase("ORD-2026-001", "Budi", 150000, 2, 0.0), // Skenario 1: pembayaran pas (tanpa diskon)
                new OrderTestCase("ORD-2026-002", "Siti", 250000, 1, 0.0), // Skenario 2: pembayaran kurang
                new OrderTestCase("ORD-2026-003", "Andi", 500000, 2, 20.0), // Skenario 3: diskon voucher 20%
                new OrderTestCase("ORD-2026-004", "Dewi", 100000, 3, 10.0), // Skenario 4: pembayaran lebih
                new OrderTestCase("ORD-2026-005", "Rina", 75000, 0, 0.0) // Skenario bonus: qty 0 -> data tidak valid
                                                                         // (BLOCKED)
        };

        // Nominal pembayaran aktual per skenario (urutan sama dengan orderSuite)
        double[] actualPayments = { // Array uang yang "dibayarkan" pelanggan
                300000, // 150.000 x 2 = 300.000 -> pas -> PASS
                200000, // Total 250.000, bayar 200.000 -> kurang 50.000 -> FAIL
                800000, // 1.000.000 - 20% = 800.000 -> pas -> PASS
                300000, // Total 270.000, bayar 300.000 -> lebih 30.000 -> FAIL
                0 // Data order tidak valid -> BLOCKED
        };

        // 2. Eksekusi pengujian
        for (int i = 0; i < orderSuite.length; i++) { // Loop melewati setiap order dalam suite
            orderSuite[i].evaluatePayment(actualPayments[i]); // Evaluasi order ke-i dengan pembayaran aktualnya
        }

        // 3. Tampilkan tabel rincian
        System.out.println(); // Cetak baris kosong sebagai jarak
        System.out.println("=== LAPORAN PENGUJIAN: E-COMMERCE AUTOMATED ORDER TRACKING ENGINE ==="); // Judul laporan
        OrderTestCase.printHeader(); // Cetak header tabel
        for (OrderTestCase tc : orderSuite) { // Loop for-each: ambil tiap order satu per satu
            tc.displayRow(); // Cetak baris data order tersebut
        }
        OrderTestCase.printFooter(); // Cetak garis penutup tabel

        // 4. Statistik
        int pass = 0, fail = 0, blocked = 0; // Penghitung jumlah tiap status, mulai dari 0
        double netRevenue = 0; // Akumulator omzet bersih (hanya dari transaksi PASS)

        for (OrderTestCase tc : orderSuite) { // Loop untuk menghitung statistik
            switch (tc.getTestStatus()) { // Cabang berdasarkan status pengujian
                case OrderTestCase.STATUS_PASS: // Jika status PASS
                    pass++; // Tambah hitungan PASS
                    netRevenue += tc.calculateGrandTotal(); // Tambahkan grand total ke omzet bersih
                    break; // Keluar dari switch
                case OrderTestCase.STATUS_FAIL: // Jika status FAIL
                    fail++; // Tambah hitungan FAIL
                    break; // Keluar dari switch
                case OrderTestCase.STATUS_BLOCKED: // Jika status BLOCKED
                    blocked++; // Tambah hitungan BLOCKED
                    break; // Keluar dari switch
                default: // Status lain (misal PENDING)
                    break; // Abaikan
            }
        }

        int total = orderSuite.length; // Jumlah seluruh test
        double passRate = total == 0 ? 0 : pass * 100.0 / total; // Persentase PASS (cegah pembagian nol)
        double failRate = total == 0 ? 0 : fail * 100.0 / total; // Persentase FAIL
        double blockedRate = total == 0 ? 0 : blocked * 100.0 / total; // Persentase BLOCKED

        System.out.println(); // Baris kosong sebagai jarak
        System.out.println("=== RINGKASAN ==="); // Judul bagian ringkasan
        System.out.println(String.format(id, "Total Akumulasi Omzet Transaksi Bersih : Rp%,.2f", netRevenue)); // Tampilkan
                                                                                                               // omzet
                                                                                                               // bersih
        System.out.println(String.format(id, "Total Test                            : %d", total)); // Tampilkan total
                                                                                                    // test
        System.out.println(String.format(id, "Jumlah PASS                           : %d (%.2f%%)", pass, passRate)); // Jumlah
                                                                                                                      // &
                                                                                                                      // persen
                                                                                                                      // PASS
        System.out.println(String.format(id, "Jumlah FAIL                           : %d (%.2f%%)", fail, failRate)); // Jumlah
                                                                                                                      // &
                                                                                                                      // persen
                                                                                                                      // FAIL
        System.out.println(
                String.format(id, "Jumlah BLOCKED                        : %d (%.2f%%)", blocked, blockedRate)); // Jumlah
                                                                                                                 // &
                                                                                                                 // persen
                                                                                                                 // BLOCKED
        System.out.println(String.format(id, "Persentase Kelulusan (PASS)           : %.2f%%", passRate)); // Persentase
                                                                                                           // kelulusan
                                                                                                           // akhir
    }
}