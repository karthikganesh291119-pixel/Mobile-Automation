package framework.core;

import io.appium.java_client.AppiumDriver;

public final class DriverManager {
    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();
    public static AppiumDriver get() { return DRIVER.get(); }
    public static void set(AppiumDriver driver) { DRIVER.set(driver); }
    public static void quit() { if (DRIVER.get() != null) { DRIVER.get().quit(); DRIVER.remove(); } }
}
