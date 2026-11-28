package retailflow.stepLib.checks;

import common.TestData;
import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginChecks extends UIInteractionSteps {

    LoginPage loginPage;

    public void loginPageIsDisplayed() {
        assertThat(loginPage.isDisplayed())
                .as("login page is displayed")
                .isTrue();
    }

    public void loginErrorIsDisplayed(String messageKey) {
        assertThat(loginPage.errorMessageText())
                .as("login error message")
                .isEqualTo(TestData.message(messageKey));
    }
}
