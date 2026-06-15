package com.premiumrenting.ui;

import com.codeborne.selenide.WebDriverRunner;
import com.premiumrenting.BaseUiTest;
import com.premiumrenting.pages.HomePage;
import com.premiumrenting.pages.PricingPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Navigation — UI")
@ResourceLock("webdriver")   // serialize with other UI tests: one browser at a time
class NavigationTest extends BaseUiTest {

    @Test
    @DisplayName("Clicking 'Pricing' navigates to the pricing page")
    void click_pricing_navigates() {
        PricingPage pricing = new HomePage().openPage().goToPricing();
        pricing.heading().shouldBe(visible);
        assertTrue(WebDriverRunner.url().contains("/pricing"),
                "URL was " + WebDriverRunner.url());
    }

    @ParameterizedTest(name = "{0} renders a heading")
    @ValueSource(strings = {"/pricing", "/explore", "/about", "/integrations", "/contact"})
    @DisplayName("Key marketing pages render content")
    void pages_render_content(String path) {
        open(path);
        $$("h1, h2").filterBy(visible).shouldHave(sizeGreaterThan(0));
        assertTrue(WebDriverRunner.url().contains(path),
                "URL was " + WebDriverRunner.url());
    }
}
