package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    @FindBy(css = "[data-test='continue-shopping']")
    private WebElementFacade continueShoppingButton;

    @FindBy(css = "[data-test='checkout']")
    private WebElementFacade checkoutButton;

    public void checkout() {
        checkoutButton.click();
    }

    public void continueShopping() {
        continueShoppingButton.click();
    }
}
