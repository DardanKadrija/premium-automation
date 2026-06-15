package com.premiumrenting.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

/** Page Object for the pricing page. */
public class PricingPage extends BasePage {

    public PricingPage openPage() {
        open("/pricing");
        waitForUrlContains("/pricing");
        return this;
    }

    /** First visible heading on the page. */
    public SelenideElement heading() {
        return $$("h1, h2").filterBy(visible).first();
    }
}
