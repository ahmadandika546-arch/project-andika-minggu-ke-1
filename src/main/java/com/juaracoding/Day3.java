package com.juaracoding;

public class Day3 {

    public static void main(String[] args) {
        String kata = "INDONESIA"; // 9 huruf

        // =================================================================
        // BAGIAN 1: MENCETAK HURUF POSISI GANJIL DARI KATA "INDONESIA"
        // =================================================================

        // CARA 1: For Loop dengan Lompatan Indeks (i += 2)
        System.out.println("--- Cara 1 (Lompatan Indeks i+=2) ---");
        for (int i = 0; i < kata.length(); i += 2) {
            System.out.print(kata.charAt(i) + " ");
        }
        System.out.println("\n");

        // CARA 2: For Loop dengan Kondisi Modulo (i % 2 == 0)
        System.out.println("--- Cara 2 (Kondisi Modulo Indeks) ---");
        for (int i = 0; i < kata.length(); i++) {
            if (i % 2 == 0) {
                System.out.print(kata.charAt(i) + " ");
            }
        }
        System.out.println("\n");

        // CARA 3: While Loop Posisi Ganjil
        System.out.println("--- Cara 3 (While Loop) ---");
        int indeks = 0;
        while (indeks < kata.length()) {
            System.out.print(kata.charAt(indeks) + " ");
            indeks += 2;
        }
        System.out.println("\n\n");

        // =================================================================
        // BAGIAN 2: MENCETAK POLA KOTAK BINTANG PERSEGI (5x5)
        // =================================================================
        System.out.println("--- Pola Kotak Bintang 5x5 ---");
        int sisi = 5;
        for (int i = 0; i < sisi; i++) {
            for (int j = 0; j < sisi; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("\n");

        // =================================================================
        // BAGIAN 3: MENCETAK POLA SEGITIGA BINTANG
        // =================================================================
        System.out.println("--- Pola Segitiga Bintang ---");
        int tinggi = 9;
        for (int i = 0; i < tinggi; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("\n");

        // =================================================================
        // BAGIAN 4: FOR-EACH ARRAY (CROSS-BROWSER TEST)
        // =================================================================
        System.out.println("--- Cross-Browser Testing ---");
        String[] browserList = { "Chrome", "Firefox", "Edge", "Safari" };
        for (String browser : browserList) {
            System.out.println("Menjalankan Cross-Browser Test pada: " + browser);
        }
        System.out.println("\n");

        // =================================================================
        // BAGIAN 5: WHILE LOOP WITH LOGIC (RETRY COUNT ELEMENT UI)
        // =================================================================
        System.out.println("--- Retry Logic Element UI ---");
        int retryCount = 0;
        int maxRetries = 3;
        boolean isElementFound = false;

        while (!isElementFound && retryCount < maxRetries) {
            retryCount++;
            System.out.println("Mencoba mencari element UI... Percobaan ke-" + retryCount);

            if (retryCount == 2) {
                isElementFound = true;
                System.out.println("-> Elemen berhasil ditemukan!");
            }
        }

    } // Penutup method main
} // Penutup class Day3
