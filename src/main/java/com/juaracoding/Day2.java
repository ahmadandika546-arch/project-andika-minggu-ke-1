package com.juaracoding;

public class Day2 {
    public static void main(String[] args) {
        // Contoh Proteksi NullPointerException pada QA Script
        String alertText = getAlertMessage(); // Bisa bernilai null jika alert tidak muncul

        // Short-circuit: jika alertText == null, bagian setelah && tidak dijalankan
        if (alertText != null && alertText.contains("Berhasil")) {
            System.out.println("Test Status: PASS");
        } else {
            System.out.println("Test Status: FAIL");
        }
    }

    // Simulasi method pengambil pesan alert (bisa mengembalikan null atau teks
    // alert)
    public static String getAlertMessage() {
        return "Data Berhasil Disimpan"; // Ubah ke null untuk menguji kondisi FAIL
    }
}
