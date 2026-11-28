package retailflow.stepLib.actions;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.CartPage;

public class CartActions extends UIInteractionSteps {

    CartPage cartPage;

    public void openCart() {
        cartPage.openCart();
    }

    public void continueShopping() {
        cartPage.continueShopping();
    }

    public void removeFromCart(String productName) {
        cartPage.removeItem(productName);
    }
}
