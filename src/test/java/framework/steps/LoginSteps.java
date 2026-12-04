package framework.steps;

import framework.config.Config;
import framework.pages.LoginPage;
import framework.pages.ProductsPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {
    private final LoginPage login = new LoginPage();
    private final ProductsPage products = new ProductsPage();

    @Given("the app is on the login screen") public void loginScreen() { assertTrue(login.isLoaded()); }
    @When("I login with valid credentials") public void validLogin() {
        login.enterUsername(Config.get("validUsername")); login.enterPassword(Config.get("validPassword")); login.submit();
    }
    @When("I login with username {string} and password {string}") public void invalidLogin(String u, String p) {
        login.enterUsername(u); login.enterPassword(p); login.submit();
    }
    @Then("I should see the products screen") public void productsScreen() { assertTrue(products.isLoaded()); }
    @Then("I should see an invalid credentials message") public void invalidMessage() { assertTrue(login.errorText().toLowerCase().contains("match")); }
    @When("I open the menu and logout") public void logout() { products.logout(); }
    @Then("I should return to the login screen") public void loginReturned() { assertTrue(login.isLoaded()); }
    @When("I add the first product to the cart") public void addToCart() { products.addFirstProductToCart(); }
    @Then("the cart should contain the selected product") public void cartContains() { products.openCart(); assertTrue(products.isCartBadgePresent()); }
}
