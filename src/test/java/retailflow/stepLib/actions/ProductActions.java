package retailflow.stepLib.actions;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.ProductsPage;

public class ProductActions extends UIInteractionSteps {

    ProductsPage productsPage;

    public void sortProductsBy(String sortOption) {
        productsPage.sortBy(sortOption);
    }

    public void addToCart(String productName) {
        productsPage.addToCart(productName);
    }

    public void removeFromProductList(String productName) {
        productsPage.removeItem(productName);
    }
}
