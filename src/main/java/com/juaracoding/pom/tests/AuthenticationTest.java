package com.juaracoding.pom.tests;

import com.juaracoding.pom.pages.DashboardPage;
import com.juaracoding.pom.pages.LoginPage;

public class AuthenticationTest extends BaseTest {
    public AuthenticationTest() {
        super("CHROME", "https://bank.juaracoding.com/login");
    }

    public void testSuccessfulLogin() {
        setUp();
        System.out.println(">> EKSEKUSI: TC-01 (Valid Login Test)");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.performLogin("sdet.lead@bank.com", "Secret@2026");

        DashboardPage dashboardPage = new DashboardPage(driver);
        boolean isLoaded = dashboardPage.isDisplayed();
        String title = dashboardPage.getHeaderTitle();

        boolean isPass = isLoaded && title.contains("Dashboard");
        recordTestResult(isPass, "TC-AUTH-01", "Valid Login Test");

        tearDown();
    }

    public static void main(String[] args) {
        AuthenticationTest authTest = new AuthenticationTest();
        authTest.testSuccessfulLogin();
        BaseTest.printSuiteExecutionReport();
    }
}