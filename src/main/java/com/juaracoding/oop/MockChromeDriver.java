package com.juaracoding.oop;

public class MockChromeDriver extends MockWebDriver {
    @Override
    public void startBrowser() {
        super.startBrowser();
        System.out.println("Memulai Google Chrome Driver v128 (V8 JavaScript Engine).");

    }
}
