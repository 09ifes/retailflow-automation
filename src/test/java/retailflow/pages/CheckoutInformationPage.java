package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CheckoutInformationPage extends BasePage {

    @FindBy(css = "[data-test='firstName']")
    private WebElementFacade firstNameInput;

    @FindBy(css = "[data-test='lastName']")
    private WebElementFacade lastNameInput;

    @FindBy(css = "[data-test='postalCode']")
    private WebElementFacade postalCodeInput;

    @FindBy(css = "[data-test='continue']")
    private WebElementFacade continueButton;

    @FindBy(css = "[data-test='error']")
    private WebElementFacade errorMessage;

    public void enterDetails(String firstName, String lastName, String postalCode) {
        fill(firstNameInput, firstName);
        fill(lastNameInput, lastName);
        fill(postalCodeInput, postalCode);
    }

    public void continueToOverview() {
        continueButton.click();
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
