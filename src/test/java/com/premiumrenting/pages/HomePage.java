package com.premiumrenting.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

/** Page Object for the Premium Renting home page. */
public class HomePage extends BasePage {

    public HomePage openPage() {
        open("/");
        return this;
    }

    public SelenideElement heroHeading() {
        return $("h1");
    }

    public SelenideElement navBar() {
        return $("nav");
    }

    public ElementsCollection navLinks() {
        return $$("nav a");
    }

    public SelenideElement demoCta() {
        return $$("a[href='/demo']").filterBy(visible).first();
    }

    /** Click the Pricing link in the navigation (read-only navigation). */
    public PricingPage goToPricing() {
        $$("a[href='/pricing']").filterBy(visible).first().click();
        waitForUrlContains("/pricing");
        return new PricingPage();
    }
}
