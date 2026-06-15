package com.premiumrenting;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Base class for UI tests. Configures Selenide once: browser, headless mode,
 * base URL, window size and timeouts. Selenium Manager auto-resolves the
 * matching driver, so there's no driver binary to install.
 *
 * Cross-browser: choose the browser with -Dbrowser=chrome|edge|firefox.
 * Parallel: JUnit runs tests concurrently (see junit-platform.properties);
 * Selenide keeps one WebDriver per thread, so each test gets its own browser.
 */
public abstract class BaseUiTest {

    @BeforeAll
    static void configureSelenide() {
        String browser = TestConfig.browser().toLowerCase();

        Configuration.browser = browser;
        Configuration.headless = TestConfig.headless();
        Configuration.baseUrl = TestConfig.baseUrl();
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 12_000;            // element wait
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60_000;

        Configuration.browserCapabilities = capabilitiesFor(browser);
    }

    private static org.openqa.selenium.MutableCapabilities capabilitiesFor(String browser) {
        switch (browser) {
            case "edge": {
                EdgeOptions edge = new EdgeOptions();           // Chromium-based
                edge.addArguments("--no-sandbox", "--disable-dev-shm-usage",
                        "--disable-gpu", "--lang=en-US");
                return edge;
            }
            case "firefox": {
                FirefoxOptions firefox = new FirefoxOptions();  // headless handled by Configuration.headless
                firefox.addPreference("intl.accept_languages", "en-US");
                return firefox;
            }
            default: {
                ChromeOptions chrome = new ChromeOptions();
                chrome.addArguments("--no-sandbox", "--disable-dev-shm-usage",
                        "--disable-gpu", "--remote-allow-origins=*", "--lang=en-US");
                return chrome;
            }
        }
    }

    @AfterEach
    void tearDown() {
        // One browser per test (per thread) keeps tests independent + parallel-safe.
        closeWebDriver();
    }
}
