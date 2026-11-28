package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(css = "[data-test='finish']")
    private WebElementFacade finishButton;

    public void finish() {
        finishButton.click();
    }
}
