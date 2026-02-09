package flows;

import core.assertions.SoftAssertManager;
import pages.HomePage;
public class HomeFlow extends BaseFlow {

    private final HomePage homePage = new HomePage();
    public void verifyHomePage(
            String expectedTitle,
            String expectedPostContent
    ) {

        SoftAssertManager.assertEquals(
                homePage.title(),
                expectedTitle,
                "Home page title mismatch"
        );

        SoftAssertManager.assertEquals(
                homePage.postContent(),
                expectedPostContent,
                "Post content text mismatch"
        );

        SoftAssertManager.assertTrue(
                homePage.isLogoutVisible(),
                "Logout link is not visible"
        );
    }
}
