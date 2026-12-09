package com.juaracoding;

public class Day5 {
    // 1. Method void: Mencetak log ke konsol
    public static void printTestHeader(String testName) {
        System.out.println("========================================");
        System.out.println("[RUNNING TEST] " + testName);
        System.out.println("========================================");
    }

    // 2. Method return type boolean: Validasi response time
    public static boolean isResponseWithinSla(long responseTimeMs, long maxThresholdMs) {
        return responseTimeMs <= maxThresholdMs;
    }

    // 3. Method Overloading: assertEquals
    // Overload 1: Memvalidasi Teks (String)
    public static boolean assertEquals(String actual, String expected, String message) {
        boolean pass = actual.equals(expected);
        System.out.printf("[%s] Expected: '%s' | Actual: '%s'\n", (pass ? "PASS" : "FAIL"), expected, actual);
        return pass;
    }

    // Overload 2: Memvalidasi Bilangan Bulat (int)
    public static boolean assertEquals(int actual, int expected, String message) {
        boolean pass = (actual == expected);
        System.out.printf("[%s] Expected: %d | Actual: %d\n", (pass ? "PASS" : "FAIL"), expected, actual);
        return pass;
    }

    // Overload 3: Memvalidasi Desimal dengan Toleransi Delta (double)
    public static boolean assertEquals(double actual, double expected, double delta, String message) {
        boolean pass = Math.abs(actual - expected) <= delta;
        System.out.printf("[%s] Expected: %.2f | Actual: %.2f (Delta: %.3f)\n", (pass ? "PASS" : "FAIL"), expected,
                actual, delta);
        return pass;
    }

    public static void main(String[] args) {
        // Bagian 1: Method void & return value
        printTestHeader("TC-LOGIN-001: Validasi API SLA");

        long actualLatency = 320;
        boolean isSlaPass = isResponseWithinSla(actualLatency, 500);

        System.out.println("Status SLA (<500ms): " + (isSlaPass ? "PASS" : "FAIL"));

        System.out.println();

        // Bagian 2: Method Overloading (assertEquals)
        assertEquals("Login Sukses", "Login Sukses", "Pesan UI");
        assertEquals(200, 200, "HTTP Status Code");
        assertEquals(1450000.50, 1450000.50, 0.001, "Total Saldo");
    }
}
