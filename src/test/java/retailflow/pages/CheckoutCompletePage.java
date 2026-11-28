package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends BasePage {

    @FindBy(css = "[data-test='complete-header']")
    private WebElementFacade confirmationHeader;

    public String confirmationHeaderText() {
        return confirmationHeader.waitUntilVisible().getText();
    }
}
