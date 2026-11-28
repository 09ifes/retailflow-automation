package retailflow.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    private WebElementFacade usernameInput;

    @FindBy(id = "password")
    private WebElementFacade passwordInput;

    @FindBy(id = "login-button")
    private WebElementFacade loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElementFacade errorMessage;

    public void enterUsername(String username) {
        fill(usernameInput, username);
    }

    public void enterPassword(String password) {
        fill(passwordInput, password);
    }

    public void submit() {
        loginButton.click();
    }

    public boolean isDisplayed() {
        return loginButton.isVisible();
    }

    public String errorMessageText() {
        return errorMessage.waitUntilVisible().getText();
    }

    private void fill(WebElementFacade field, String value) {
        field.clear();
        if (value != null && !value.isEmpty()) {
            field.sendKeys(value);
        }
    }
}
