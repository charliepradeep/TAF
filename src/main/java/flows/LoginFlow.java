package flows;

import pages.LoginPage;

public class LoginFlow extends BaseFlow {

    private final LoginPage loginPage = new LoginPage();

    public void loginAs(String user, String pass) {
        step("Logging in as user: " + user);
        loginPage.login(user, pass);
        verifyAll();
    }
}
