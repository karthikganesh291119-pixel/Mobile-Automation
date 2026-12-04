package framework.pages;

import framework.core.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By username = accessibility("test-Username");
    private final By password = accessibility("test-Password");
    private final By login = accessibility("test-LOGIN");
    private final By error = accessibility("test-Error message");

    public void enterUsername(String value) { visible(username).clear(); visible(username).sendKeys(value); }
    public void enterPassword(String value) { visible(password).clear(); visible(password).sendKeys(value); }
    public void submit() { clickable(login).click(); }
    public boolean isLoaded() { return isDisplayed(username) && isDisplayed(password); }
    public String errorText() { return visible(error).getText(); }
}
