package retailflow.stepLib.actions;

import common.Credentials;
import common.TestData;
import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.LoginPage;

public class LoginActions extends UIInteractionSteps {

    LoginPage loginPage;

    public void openLoginPage() {
        loginPage.open();
    }

    public void loginWithCredentials(String credentialsKey) {
        Credentials credentials = TestData.user(credentialsKey);
        submitLoginForm(credentials.username(), credentials.password());
    }

    public void submitLoginForm(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.submit();
    }
}
