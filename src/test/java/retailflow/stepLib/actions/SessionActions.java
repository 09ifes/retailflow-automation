package retailflow.stepLib.actions;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.ProductsPage;

public class SessionActions extends UIInteractionSteps {

    ProductsPage productsPage;

    public void logOut() {
        productsPage.openMenu();
        productsPage.clickLogout();
    }
}
