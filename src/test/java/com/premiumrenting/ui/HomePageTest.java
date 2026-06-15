package com.premiumrenting.ui;

import com.premiumrenting.BaseUiTest;
import com.premiumrenting.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.title;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Home page — UI")
// Share one exclusive "webdriver" lock across all UI tests so only one browser
// session runs at a time (reliable on every browser). API tests have no lock and
// still run in parallel; cross-browser parallelism is handled by the CI matrix.
@ResourceLock("webdriver")
class HomePageTest extends BaseUiTest {

    private final HomePage home = new HomePage();

    @Test
    @DisplayName("Loads with the expected page title")
    void homepage_has_title() {
        home.openPage();
        assertTrue(String.valueOf(title()).contains("Premium Renting"),
                "Unexpected title: " + title());
    }

    @Test
    @DisplayName("Hero heading is rendered and not empty")
    void hero_heading_visible() {
        home.openPage();
        home.heroHeading().shouldBe(visible).shouldNotBe(empty);
    }

    @Test
    @DisplayName("Primary navigation has multiple links")
    void navigation_present() {
        home.openPage();
        home.navBar().shouldBe(visible);
        home.navLinks().shouldHave(sizeGreaterThan(2));
    }

    @Test
    @DisplayName("'Book a demo' CTA links to /demo")
    void demo_cta_links_to_demo() {
        home.openPage();
        home.demoCta().shouldBe(visible).shouldHave(attributeMatching("href", ".*/demo"));
    }
}
