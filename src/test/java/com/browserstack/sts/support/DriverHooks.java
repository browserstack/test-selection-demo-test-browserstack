package com.browserstack.sts.support;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/** The BrowserStack SDK agent redirects this driver to the remote grid per browserstack.yml. */
public class DriverHooks {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver driver() {
        return DRIVER.get();
    }

    public static String baseUrl() {
        return System.getProperty("app.url", "https://demo-app-sts-v2.surge.sh");
    }

    @Before
    public void start() {
        DRIVER.set(new ChromeDriver());
    }

    @After
    public void stop() {
        WebDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();
        }
    }
}
