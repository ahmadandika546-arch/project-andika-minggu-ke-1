package com.juaracoding;

import java.util.Locale; // Import class Locale untuk mengatur format angka ala Indonesia (titik ribuan, koma desimal)

/**
 * Class Model Entitas Uji untuk E-Commerce Automated Order Tracking Engine.
 * Setiap objek mewakili satu skenario pengujian pembayaran sebuah order.
 */
public class OrderTestCase { // Deklarasi class publik; nama class harus sama dengan nama file

    // ===== Konstanta =====
    public static final String STATUS_PENDING = "PENDING"; // Status awal: order belum dievaluasi
    public static final String STATUS_PASS = "PASS"; // Status lulus: nominal bayar cocok dengan grand total
    public static final String STATUS_FAIL = "FAIL"; // Status gagal: nominal bayar tidak cocok (kurang/lebih)
    public static final String STATUS_BLOCKED = "BLOCKED"; // Status terblokir: data order tidak valid, uji tidak bisa
                                                           // jalan
    private static final double TOLERANCE = 200; // Batas toleransi selisih untuk perbandingan angka desimal
    private static final Locale ID = new Locale("id", "ID"); // Objek locale Indonesia untuk format angka

    // ===== Attributes / Fields =====
    private String orderId; // ID order, contoh "ORD-2026-001"
    private String customerName; // Nama pelanggan
    private double itemPrice; // Harga satuan barang
    private int quantity; // Jumlah barang yang dibeli
    private double voucherDiscountPercent; // Persentase diskon voucher (10.0 = 10%)
    private String testStatus; // Hasil pengujian: PASS / FAIL / BLOCKED (atau PENDING)
    private String failureReason; // Catatan penyebab gagal (default "-")

    // ===== Constructor =====
    public OrderTestCase(String orderId, String customerName, double itemPrice,
            int quantity, double voucherDiscountPercent) { // Constructor berparameter untuk mengisi field dasar
        this.orderId = orderId; // Simpan ID order ke field milik objek
        this.customerName = customerName; // Simpan nama pelanggan
        this.itemPrice = itemPrice; // Simpan harga barang
        this.quantity = quantity; // Simpan kuantitas
        this.voucherDiscountPercent = voucherDiscountPercent; // Simpan persentase diskon
        this.testStatus = STATUS_PENDING; // Set status awal: belum diuji
        this.failureReason = "-"; // Set catatan kegagalan default
    }

    // ===== Methods utama =====
    public double calculateSubtotal() { // Menghitung total harga sebelum diskon
        return itemPrice * quantity; // Subtotal = harga x kuantitas
    }

    public double calculateDiscountAmount() { // Menghitung nominal potongan diskon
        return calculateSubtotal() * (voucherDiscountPercent / 100.0); // Nominal diskon = subtotal x (persen / 100)
    }

    public double calculateGrandTotal() { // Menghitung total yang harus dibayar
        return calculateSubtotal() - calculateDiscountAmount(); // Grand total = subtotal - diskon
    }

    /**
     * Membandingkan pembayaran aktual dengan grand total (toleransi 0.001).
     * PASS -> cocok, FAIL -> tidak cocok, BLOCKED -> data tidak valid.
     */
    public void evaluatePayment(double actualAmountPaid) { // Mengevaluasi hasil pembayaran dan mengubah status
        String invalid = validateData(actualAmountPaid); // Cek validitas data; hasilnya pesan error atau null
        if (invalid != null) { // Jika ada data yang tidak valid...
            testStatus = STATUS_BLOCKED; // ...tandai pengujian sebagai BLOCKED
            failureReason = invalid; // ...simpan alasan data tidak valid
            return; // ...hentikan method, tidak perlu cek pembayaran
        }

        double grandTotal = calculateGrandTotal(); // Ambil total yang seharusnya dibayar
        double diff = actualAmountPaid - grandTotal; // Hitung selisih: negatif = kurang, positif = lebih

        if (Math.abs(diff) <= TOLERANCE) { // Jika selisih (nilai mutlak) masih dalam toleransi
            testStatus = STATUS_PASS; // Pembayaran cocok -> PASS
            failureReason = "-"; // Tidak ada kegagalan
        } else { // Jika selisih melebihi toleransi
            testStatus = STATUS_FAIL; // Pembayaran tidak cocok -> FAIL
            if (diff < 0) { // Selisih negatif berarti pembayaran kurang
                failureReason = "Underpaid: kurang Rp" + rupiah(Math.abs(diff)); // Catat nominal kekurangan
            } else { // Selisih positif berarti pembayaran berlebih
                failureReason = "Overpaid: lebih Rp" + rupiah(diff); // Catat nominal kelebihan
            }
        }
    }

    /** Mengembalikan pesan error jika data tidak valid, atau null jika valid. */
    private String validateData(double actualAmountPaid) { // Method bantu internal (private) untuk validasi data
        if (itemPrice <= 0)
            return "Harga barang tidak valid"; // Harga harus lebih dari 0
        if (quantity <= 0)
            return "Kuantitas tidak valid"; // Kuantitas harus lebih dari 0
        if (voucherDiscountPercent < 0 || voucherDiscountPercent > 100) // Diskon harus berada di rentang 0-100
            return "Diskon voucher di luar 0-100%"; // Pesan error jika diskon di luar rentang
        if (actualAmountPaid < 0)
            return "Nominal bayar negatif"; // Nominal bayar tidak boleh negatif
        return null; // null = semua data valid
    }

    // ===== Output tabel konsol =====
    public static void printHeader() { // Mencetak header tabel (static: tak perlu objek)
        String line = garis(); // Ambil string garis pembatas tabel
        System.out.println(line); // Cetak garis atas
        System.out.println(String.format("| %-13s | %-12s | %14s | %3s | %6s | %14s | %-7s | %-30s |", // Format judul
                                                                                                       // kolom dengan
                                                                                                       // lebar tetap
                "Order ID", "Pelanggan", "Harga", "Qty", "Diskon", "Grand Total", "Status", "Catatan")); // Isi judul
                                                                                                         // tiap kolom
        System.out.println(line); // Cetak garis bawah header
    }

    public static void printFooter() { // Mencetak garis penutup tabel
        System.out.println(garis()); // Cetak garis pembatas
    }

    private static String garis() { // Method bantu: menghasilkan garis pembatas
        return "+---------------+--------------+----------------+-----+--------+----------------+---------+--------------------------------+"; // Lebar
                                                                                                                                               // sesuai
                                                                                                                                               // kolom
                                                                                                                                               // tabel
    }

    public void displayRow() { // Mencetak satu baris data order dalam format tabel
        System.out.println(String.format(ID, // Format dengan locale Indonesia
                "| %-13s | %-12s | %,14.2f | %3d | %5.1f%% | %,14.2f | %-7s | %-30s |", // Pola format tiap kolom (%% =
                                                                                        // tanda persen)
                orderId, customerName, itemPrice, quantity, voucherDiscountPercent, // Data order: ID, nama, harga, qty,
                                                                                    // diskon
                calculateGrandTotal(), testStatus, failureReason)); // Grand total, status, dan catatan
    }

    // ===== Helper =====
    private static String rupiah(double value) { // Method bantu: format angka ke gaya Rupiah
        return String.format(ID, "%,.2f", value); // Contoh: 50000 -> "50.000,00"
    }

    // ===== Getter =====
    public String getOrderId() {
        return orderId;
    } // Mengambil ID order

    public String getCustomerName() {
        return customerName;
    } // Mengambil nama pelanggan

    public double getItemPrice() {
        return itemPrice;
    } // Mengambil harga barang

    public int getQuantity() {
        return quantity;
    } // Mengambil kuantitas

    public double getVoucherDiscountPercent() {
        return voucherDiscountPercent;
    } // Mengambil persentase diskon

    public String getTestStatus() {
        return testStatus;
    } // Mengambil status pengujian (dipakai Runner untuk statistik)

    public String getFailureReason() {
        return failureReason;
    } // Mengambil catatan kegagalan
}