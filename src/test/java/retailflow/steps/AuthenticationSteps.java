package retailflow.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import retailflow.stepLib.actions.LoginActions;
import retailflow.stepLib.actions.SessionActions;
import retailflow.stepLib.checks.LoginChecks;
import retailflow.stepLib.checks.ProductsChecks;

public class AuthenticationSteps {

    @Steps
    LoginActions loginActions;

    @Steps
    SessionActions sessionActions;

    @Steps
    LoginChecks loginChecks;

    @Steps
    ProductsChecks productsChecks;

    @Given("the shopper is on the login page")
    public void theShopperIsOnTheLoginPage() {
        loginActions.openLoginPage();
    }

    @When("the shopper logs in with the {string} credentials")
    public void theShopperLogsInWithTheCredentials(String credentialsKey) {
        loginActions.loginWithCredentials(credentialsKey);
    }

    @When("the shopper submits the login form with username {string} and password {string}")
    public void theShopperSubmitsTheLoginForm(String username, String password) {
        loginActions.submitLoginForm(username, password);
    }

    @When("the shopper logs out")
    public void theShopperLogsOut() {
        sessionActions.logOut();
    }

    @Then("the products page is displayed")
    public void theProductsPageIsDisplayed() {
        productsChecks.productsPageIsDisplayed();
    }

    @Then("the login page is displayed")
    public void theLoginPageIsDisplayed() {
        loginChecks.loginPageIsDisplayed();
    }

    @Then("the login error {string} is displayed")
    public void theLoginErrorIsDisplayed(String messageKey) {
        loginChecks.loginErrorIsDisplayed(messageKey);
    }
}
