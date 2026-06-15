package com.premiumrenting.pages;

import com.codeborne.selenide.Selenide;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.function.Function;

/** Shared helpers for page objects. */
public abstract class BasePage {

    /** Wait for client-side (SPA) navigation to land on the expected route. */
    protected void waitForUrlContains(String fragment) {
        Selenide.Wait()
                .withTimeout(Duration.ofSeconds(10))
                .until((Function<WebDriver, Boolean>) d ->
                        d.getCurrentUrl().contains(fragment));
    }
}
