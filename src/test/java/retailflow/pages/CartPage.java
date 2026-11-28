package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "[data-test='continue-shopping']")
    private WebElementFacade continueShoppingButton;

    public void continueShopping() {
        continueShoppingButton.click();
    }
}
