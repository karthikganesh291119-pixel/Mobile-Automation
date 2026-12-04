package framework.pages;

import framework.core.BasePage;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {
    private final By products = accessibility("test-PRODUCTS");
    private final By menu = accessibility("test-Menu");
    private final By cart = accessibility("test-Cart");
    private final By addToCart = accessibility("test-ADD TO CART");
    private final By logout = accessibility("test-LOGOUT");

    public boolean isLoaded() { return isDisplayed(products); }
    public void openMenu() { clickable(menu).click(); }
    public void logout() { openMenu(); clickable(logout).click(); }
    public void addFirstProductToCart() { clickable(addToCart).click(); }
    public void openCart() { clickable(cart).click(); }
    public boolean isCartBadgePresent() { return isDisplayed(cart); }
}
