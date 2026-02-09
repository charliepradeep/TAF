package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private static final By TITLE = By.className("post-title");
    private static final By POST_CONTENT = By.cssSelector("div.post-content strong");
    private static final By LOGOUT_LINK = By.linkText("Log out");

    // ---------- Getters ----------
    public String title() {
        return textOf(TITLE);
    }

    public String postContent() {
        return textOf(POST_CONTENT);
    }

    public boolean isLogoutVisible() {
        return isDisplayed(LOGOUT_LINK);
    }


}
