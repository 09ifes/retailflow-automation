package retailflow.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public abstract class BasePage extends PageObject {

    @FindBy(css = "[data-test='title']")
    private WebElementFacade pageTitle;

    @FindBy(id = "react-burger-menu-btn")
    private WebElementFacade menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElementFacade logoutLink;

    @FindBy(css = "[data-test='shopping-cart-link']")
    private WebElementFacade cartLink;

    @FindBy(css = "[data-test='shopping-cart-badge']")
    private WebElementFacade cartBadge;

    @FindBy(css = "[data-test='inventory-item']")
    private List<WebElementFacade> itemCards;

    @FindBy(css = "[data-test='inventory-item-name']")
    private List<WebElementFacade> itemNameLabels;

    public boolean isDisplayed() {
        return pageTitle.isVisible();
    }

    public String title() {
        return pageTitle.getText();
    }

    public void openMenu() {
        menuButton.click();
    }

    public void clickLogout() {
        logoutLink.waitUntilClickable().click();
    }

    public void openCart() {
        cartLink.click();
    }

    public boolean isCartBadgeDisplayed() {
        return cartBadge.isCurrentlyVisible();
    }

    public int cartBadgeCount() {
        return Integer.parseInt(cartBadge.getText().trim());
    }

    public List<String> itemNames() {
        return itemNameLabels.stream().map(WebElementFacade::getText).toList();
    }

    public void removeItem(String productName) {
        cardFor(productName).findBy("[data-test^='remove']").click();
    }

    protected WebElementFacade cardFor(String productName) {
        return itemCards.stream()
                .filter(card -> card.findBy("[data-test='inventory-item-name']").getText().equals(productName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No product named '" + productName + "' is displayed on this page"));
    }
}
