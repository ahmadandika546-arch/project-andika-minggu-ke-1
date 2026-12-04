package com.juaracoding.tugas;

import java.text.NumberFormat;
import java.util.Locale;

public class CartMatrixValidator {

    public static void main(String[] args) {
        // 1. Inisialisasi Dataset Item Belanja
        String[] namaBarang = {
                "Laptop Asus SDET",
                "Mechanical Keyboard",
                "Mouse Wireless",
                "USB-C Hub",
                "Monitor 24 Inch"
        };
        long[] hargaSatuan = { 14500000L, 850000L, 250000L, 350000L, 2100000L };
        int[] kuantitasBeli = { 1, 2, 2, 1, 1 };
        boolean[] statusStok = { true, true, true, false, true };

        // Variabel akumulator & pelacak
        long totalBelanjaBersih = 0;
        String barangPalingMahal = "-";
        long hargaTertinggi = 0;

        // Formatter Rupiah standar Indonesia
        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        rupiahFormat.setMaximumFractionDigits(0);

        System.out.println("=== PROSES VALIDASI KERANJANG BELANJA ===");

        // 2. Iterasi & Validasi Bisnis
        for (int i = 0; i < namaBarang.length; i++) {
            // Validasi ketersediaan stok
            if (!statusStok[i]) {
                System.out.println("Warning: " + namaBarang[i] + " Stok Kosong!");
                continue;
            }

            // Kalkulasi subtotal item yang tersedia
            long subtotal = hargaSatuan[i] * kuantitasBeli[i];
            totalBelanjaBersih += subtotal;

            // Cek barang paling mahal yang berhasil dibeli (berdasarkan harga satuan)
            if (hargaSatuan[i] > hargaTertinggi) {
                hargaTertinggi = hargaSatuan[i];
                barangPalingMahal = namaBarang[i];
            }
        }

        // 3. Kalkulasi Diskon Voucher
        long diskon = 0;
        String keteranganDiskon = "Tidak ada diskon";

        if (totalBelanjaBersih >= 10_000_000L) {
            diskon = (long) (totalBelanjaBersih * 0.10);
            // Terapkan batas maksimal diskon Rp 1.500.000
            if (diskon > 1_500_000L) {
                diskon = 1_500_000L;
                keteranganDiskon = "Diskon 10% (Maks. Rp1.500.000)";
            } else {
                keteranganDiskon = "Diskon 10%";
            }
        } else if (totalBelanjaBersih >= 5_000_000L) {
            diskon = (long) (totalBelanjaBersih * 0.05);
            keteranganDiskon = "Diskon 5%";
        }

        long totalBayarAkhir = totalBelanjaBersih - diskon;

        // 4. Cetak Struk Rincian Pengujian
        System.out.println("\n=======================================================");
        System.out.println("               STRUK RINCIAN PENGUJIAN                 ");
        System.out.println("=======================================================");
        System.out.printf("%-22s | %-4s | %-14s | %-14s%n", "Nama Barang", "Qty", "Harga Satuan", "Subtotal");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < namaBarang.length; i++) {
            if (!statusStok[i]) {
                continue;
            }
            long subtotal = hargaSatuan[i] * kuantitasBeli[i];
            System.out.printf("%-22s | %-4d | %-14s | %-14s%n",
                    namaBarang[i],
                    kuantitasBeli[i],
                    rupiahFormat.format(hargaSatuan[i]),
                    rupiahFormat.format(subtotal));
        }

        System.out.println("-------------------------------------------------------");
        System.out.println(
                "Item Termahal Dibeli   : " + barangPalingMahal + " (" + rupiahFormat.format(hargaTertinggi) + ")");
        System.out.println("Total Belanja Bersih   : " + rupiahFormat.format(totalBelanjaBersih));
        System.out.println("Potongan Voucher       : -" + rupiahFormat.format(diskon) + " [" + keteranganDiskon + "]");
        System.out.println("=======================================================");
        System.out.println("TOTAL BAYAR AKHIR      : " + rupiahFormat.format(totalBayarAkhir));
        System.out.println("=======================================================");
    }
}