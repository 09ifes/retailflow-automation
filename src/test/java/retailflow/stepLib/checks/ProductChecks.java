package retailflow.stepLib.checks;

import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.ProductsPage;

import java.math.BigDecimal;
import java.util.Comparator;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductChecks extends UIInteractionSteps {

    ProductsPage productsPage;

    public void productsAreListedInOrder(String sortOption) {
        switch (sortOption) {
            case "Name (A to Z)" -> assertThat(productsPage.itemNames())
                    .as("product names")
                    .isSortedAccordingTo(Comparator.<String>naturalOrder());
            case "Name (Z to A)" -> assertThat(productsPage.itemNames())
                    .as("product names")
                    .isSortedAccordingTo(Comparator.<String>reverseOrder());
            case "Price (low to high)" -> assertThat(productsPage.prices())
                    .as("product prices")
                    .isSortedAccordingTo(Comparator.<BigDecimal>naturalOrder());
            case "Price (high to low)" -> assertThat(productsPage.prices())
                    .as("product prices")
                    .isSortedAccordingTo(Comparator.<BigDecimal>reverseOrder());
            default -> throw new IllegalArgumentException("Unknown sort option: " + sortOption);
        }
    }
}
