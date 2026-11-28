package retailflow.pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.math.BigDecimal;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = "[data-test='product-sort-container']")
    private WebElementFacade sortDropdown;

    @FindBy(css = "[data-test='inventory-item-price']")
    private List<WebElementFacade> itemPriceLabels;

    public void sortBy(String sortOption) {
        sortDropdown.selectByVisibleText(sortOption);
    }

    public List<BigDecimal> prices() {
        return itemPriceLabels.stream()
                .map(label -> new BigDecimal(label.getText().replace("$", "").trim()))
                .toList();
    }

    public void addToCart(String productName) {
        cardFor(productName).findBy("[data-test^='add-to-cart']").click();
    }
}
