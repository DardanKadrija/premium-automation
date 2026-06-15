package com.premiumrenting;

/**
 * Test settings, overridable from the command line with -D flags.
 * Examples:
 *   mvn test -Dheadless=false
 *   mvn test -DbaseUrl=https://staging.premium-renting.com
 */
public final class TestConfig {

    private TestConfig() {
    }

    public static String baseUrl() {
        return System.getProperty("baseUrl", "https://premium-renting.com");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "true"));
    }

    public static String browser() {
        return System.getProperty("browser", "chrome");
    }

    /** Max acceptable homepage response time (ms) for the health check. */
    public static long maxResponseMillis() {
        return Long.parseLong(System.getProperty("maxResponseMillis", "4000"));
    }
}
