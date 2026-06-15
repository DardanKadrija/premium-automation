package com.premiumrenting.api;

import com.premiumrenting.TestConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * API / health checks via REST Assured. No browser needed — fast, and ideal for
 * a scheduled "is the site healthy?" monitor in CI.
 */
@DisplayName("API + Health")
class ApiHealthTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = TestConfig.baseUrl();
    }

    @ParameterizedTest(name = "GET {0} returns 200")
    @ValueSource(strings = {"/", "/pricing", "/explore", "/demo", "/about",
            "/integrations", "/contact", "/blog", "/status"})
    @DisplayName("All key routes return HTTP 200")
    void route_returns_200(String path) {
        given().redirects().follow(true)
                .when().get(path)
                .then().statusCode(200);
    }

    @Test
    @DisplayName("Homepage serves HTML and responds within the SLA")
    void homepage_html_and_fast() {
        Response r = given().when().get("/");
        assertTrue(r.statusCode() == 200, "status was " + r.statusCode());
        assertTrue(r.contentType() != null && r.contentType().contains("text/html"),
                "content-type was " + r.contentType());
        assertTrue(r.time() < TestConfig.maxResponseMillis(),
                "homepage took " + r.time() + "ms (limit " + TestConfig.maxResponseMillis() + ")");
    }

    @Test
    @DisplayName("robots.txt is present")
    void robots_present() {
        given().when().get("/robots.txt").then().statusCode(200);
    }
}
