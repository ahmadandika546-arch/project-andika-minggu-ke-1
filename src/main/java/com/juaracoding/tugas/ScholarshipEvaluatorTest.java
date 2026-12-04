package com.juaracoding.tugas;

import java.util.Locale;
import java.util.Scanner;

public class ScholarshipEvaluatorTest {
    public static void main(String[] args) {
        // Menggunakan Locale.US agar format desimal konsisten menggunakan titik
        // (contoh: 86.00)
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=================================================");
        System.out.println("   INPUT DATA PENDAFTAR BEASISWA JUARACODING     ");
        System.out.println("=================================================");

        // 1. Input Data Pendaftar dari Terminal
        System.out.print("1. ID Pendaftar (Contoh: BEASISWA-2026-8801) : ");
        String applicantId = scanner.nextLine();

        System.out.print("2. Nama Lengkap Pendaftar                    : ");
        String applicantName = scanner.nextLine();

        System.out.print("3. Jenjang Pendidikan (SMK/D3/S1/S2)         : ");
        String educationInput = scanner.nextLine().trim().toUpperCase();

        System.out.print("4. Skor Tes Logika (0.0 - 100.0)             : ");
        double logicScore = scanner.nextDouble();

        System.out.print("5. Skor Tes Coding Java Dasar (0.0 - 100.0)  : ");
        double codingScore = scanner.nextDouble();

        System.out.print("6. Kelengkapan Dokumen (true/false)          : ");
        boolean hasCompletedDocuments = scanner.nextBoolean();

        System.out.print("7. Pengalaman Kerja dalam Tahun (int)        : ");
        int yearsOfExperience = scanner.nextInt();

        // Validasi Jenjang Pendidikan menggunakan Modern Switch Expression
        String educationLevel = switch (educationInput) {
            case "SMK", "D3", "S1", "S2" -> educationInput;
            default -> educationInput + " (Tidak Valid)";
        };

        // 2. Perhitungan Skor Rata-Rata Tertimbang (40% Logika + 60% Coding)
        double averageScore = (logicScore * 0.40) + (codingScore * 0.60);

        // 3. Penentuan Grade Pencapaian
        String grade;
        if (averageScore >= 85.0) {
            grade = "A (EXCELLENT)";
        } else if (averageScore >= 75.0) {
            grade = "B (GOOD)";
        } else if (averageScore >= 65.0) {
            grade = "C (SATISFACTORY)";
        } else {
            grade = "D (UNQUALIFIED)";
        }

        // 4. Evaluasi Kategori Beasiswa & Status Pengujian (Nested if & Logika Boolean)
        String eligibilityStatus;
        String testStatus;

        if (!hasCompletedDocuments) {
            eligibilityStatus = "REJECTED (Dokumen Administrasi Tidak Lengkap)";
            testStatus = "FAIL [REJECTED]";
        } else {
            // Dokumen Lengkap (hasCompletedDocuments == true)
            if (averageScore >= 85.0) {
                eligibilityStatus = "FULL_SCHOLARSHIP_100% (Beasiswa Penuh Bebas Biaya)";
                testStatus = "PASS [QUALIFIED]";
            } else if (averageScore >= 75.0) {
                // Rentang Skor >= 75.0 dan < 85.0
                if (yearsOfExperience >= 1) {
                    eligibilityStatus = "PARTIAL_SCHOLARSHIP_75%";
                } else {
                    eligibilityStatus = "PARTIAL_SCHOLARSHIP_50%";
                }
                testStatus = "PASS [QUALIFIED]";
            } else {
                // Skor < 75.0
                eligibilityStatus = "REGULAR_ADMISSION (Tidak Mendapatkan Beasiswa)";
                testStatus = "FAIL [UNQUALIFIED]";
            }
        }

        // Format Teks Status Kelengkapan Dokumen
        String documentText = hasCompletedDocuments ? "Lengkap (TRUE)" : "Tidak Lengkap (FALSE)";

        // 5. Output Console Sesuai Spesifikasi Gambar
        System.out.println("\n=================================================");
        System.out.println("   JUARACODING - SCHOLARSHIP QUALIFICATION ENGINE");
        System.out.println("         Bootcamp SQA Automation 2026            ");
        System.out.println("=================================================");
        System.out.println("ID Pendaftar       : " + applicantId);
        System.out.println("Nama Lengkap       : " + applicantName);
        System.out.println("Pendidikan Terakhir: " + educationLevel);
        System.out.println("Pengalaman Kerja   : " + yearsOfExperience + " Tahun");
        System.out.println("Dokumen Lengkap    : " + documentText);
        System.out.println("-------------------------------------------------");
        System.out.println("Skor Tes Logika    : " + String.format(Locale.US, "%.2f", logicScore) + " (Bobot 40%)");
        System.out.println("Skor Tes Coding    : " + String.format(Locale.US, "%.2f", codingScore) + " (Bobot 60%)");
        System.out.println("SKOR RATA-RATA     : " + String.format(Locale.US, "%.2f", averageScore));
        System.out.println("GRADE PENCAPAIAN   : " + grade);
        System.out.println("-------------------------------------------------");
        System.out.println("HASIL KELAYAKAN    : " + eligibilityStatus);
        System.out.println("STATUS PENGUJIAN   : " + testStatus);
        System.out.println("=================================================");

        scanner.close();
    }
}