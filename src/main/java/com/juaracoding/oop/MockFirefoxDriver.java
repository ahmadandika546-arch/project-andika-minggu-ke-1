package com.juaracoding.oop;

public class MockFirefoxDriver extends MockChromeDriver {

    @Override
    public void startBrowser() {
        System.out.println("Memulai Mozilla Firefox GeckoDriver (SpiderMonkeyEngine)..");
    }

}
