package retailflow.stepLib.checks;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.CartPage;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CartChecks extends UIInteractionSteps {

    CartPage cartPage;

    public void cartPageIsDisplayed() {
        assertThat(cartPage.isDisplayed())
                .as("cart page is displayed")
                .isTrue();
        assertThat(cartPage.title())
                .as("cart page title")
                .isEqualTo("Your Cart");
    }

    public void cartBadgeShows(int expectedCount) {
        assertThat(cartPage.isCartBadgeDisplayed())
                .as("cart badge is displayed")
                .isTrue();
        assertThat(cartPage.cartBadgeCount())
                .as("cart badge count")
                .isEqualTo(expectedCount);
    }

    public void cartBadgeIsNotDisplayed() {
        assertThat(cartPage.isCartBadgeDisplayed())
                .as("cart badge is displayed")
                .isFalse();
    }

    public void cartContainsOnly(List<String> expectedProducts) {
        assertThat(cartPage.itemNames())
                .as("products in the cart")
                .containsExactlyInAnyOrderElementsOf(expectedProducts);
    }
}
