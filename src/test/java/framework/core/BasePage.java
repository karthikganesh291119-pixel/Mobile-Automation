package framework.core;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class BasePage {
    protected final AppiumDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        driver = DriverManager.get();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected By accessibility(String id) { return AppiumBy.accessibilityId(id); }
    protected WebElement visible(By locator) { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); }
    protected WebElement clickable(By locator) { return wait.until(ExpectedConditions.elementToBeClickable(locator)); }
    public boolean isDisplayed(By locator) {
        try { return visible(locator).isDisplayed(); } catch (RuntimeException e) { return false; }
    }
}
