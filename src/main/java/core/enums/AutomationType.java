package core.enums;

/**
 * Determines which automation channel should be initialized
 * WEB    → Selenium / Playwright
 * MOBILE → Appium
 * API    → REST Assured
 */
public enum AutomationType {
    WEB,
    MOBILE,
    API
}
