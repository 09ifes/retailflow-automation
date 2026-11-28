package retailflow.stepLib.checks;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.ProductsPage;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductsChecks extends UIInteractionSteps {

    ProductsPage productsPage;

    public void productsPageIsDisplayed() {
        assertThat(productsPage.isDisplayed())
                .as("products page is displayed")
                .isTrue();
        assertThat(productsPage.title())
                .as("products page title")
                .isEqualTo("Products");
    }
}
