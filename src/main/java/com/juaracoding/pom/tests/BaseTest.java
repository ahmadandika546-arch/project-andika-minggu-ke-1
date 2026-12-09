package com.juaracoding.pom.tests;

import com.juaracoding.pom.driver.ChromeDriver;
import com.juaracoding.pom.driver.WebDriver;

public class BaseTest {
    public static final String DEFAULT_ENVIRONMENT_URL = "https://app.juaracoding.com";
    public static final String DEFAULT_BROWSER = "CHROME";
    public static final int IMPLICIT_WAIT_MS = 2000;
    public static final String TEST_FRAMEWORK_NAME = "JuaraCoding SQA Automation Engine 2026";

    public static int totalTestsExecuted = 0;
    public static int totalTestsPassed = 0;
    public static int totalTestsFailed = 0;

    protected WebDriver driver;
    protected String currentBrowser;
    protected String currentUrl;

    public BaseTest() {
        this(DEFAULT_BROWSER, DEFAULT_ENVIRONMENT_URL);
    }

    public BaseTest(String browser, String url) {
        this.currentBrowser = browser;
        this.currentUrl = url;
    }

    public void setUp() {
        System.out.println("==========================================================");
        System.out.println("[BEFORE METHOD] Memulai Lifecycle Test Runner: " + TEST_FRAMEWORK_NAME);
        System.out.println("[CONFIG] Browser: " + this.currentBrowser + " | URL: " + this.currentUrl);

        this.driver = new ChromeDriver();
        this.driver.get(this.currentUrl);
        totalTestsExecuted++;
    }

    public void tearDown() {
        System.out.println("[AFTER METHOD] Membersihkan sesi pengujian...");
        if (this.driver != null) {
            this.driver.quit();
        }
        System.out.println("==========================================================\n");
    }

    public void recordTestResult(boolean isPass, String testId, String scenarioName) {
        if (isPass) {
            totalTestsPassed++;
            System.out.printf(">> HASIL AKHIR: [%s] %s -> [PASS]\n", testId, scenarioName);
        } else {
            totalTestsFailed++;
            System.out.printf(">> HASIL AKHIR: [%s] %s -> [FAIL]\n", testId, scenarioName);
        }
    }

    public static void printSuiteExecutionReport() {
        System.out.println("==========================================================");
        System.out.println("         REKAPITULASI AKHIR PENGUJIAN OTOMASI             ");
        System.out.println("==========================================================");
        System.out.println("Framework Versi       : " + TEST_FRAMEWORK_NAME);
        System.out.println("Total Test Dijalankan : " + totalTestsExecuted);
        System.out.println("Total Test Berhasil   : " + totalTestsPassed);
        System.out.println("Total Test Gagal      : " + totalTestsFailed);

        double passRate = (totalTestsExecuted > 0) ? ((double) totalTestsPassed / totalTestsExecuted * 100.0) : 0.0;
        System.out.printf("Tingkat Kelulusan (%%) : %.2f %%\n", passRate);
        System.out
                .println("Status Deployment     : " + (totalTestsFailed == 0 ? "[APPROVED] Siap Deploy" : "[BLOCKED]"));
        System.out.println("==========================================================");
    }
}