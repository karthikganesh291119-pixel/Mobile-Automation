package framework.core;

import framework.config.Config;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.AppiumDriver;
import java.net.URI;
import java.nio.file.Path;

public final class DriverFactory {
    public static AppiumDriver create() throws Exception {
        URI server = URI.create(Config.get("serverUrl"));
        Path app = Path.of(Config.get("app")).toAbsolutePath();
        if ("android".equalsIgnoreCase(Config.platform())) {
            UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("deviceName")).setApp(app.toString())
                .setAppPackage(Config.get("appPackage")).setAppActivity(Config.get("appActivity"));
            String version = Config.get("platformVersion");
            if (version != null && !version.isBlank()) options.setPlatformVersion(version);
            return new AndroidDriver(server.toURL(), options);
        }
        XCUITestOptions options = new XCUITestOptions()
            .setDeviceName(Config.get("deviceName")).setApp(app.toString())
            .setBundleId(Config.get("bundleId"));
        String version = Config.get("platformVersion");
        if (version != null && !version.isBlank()) options.setPlatformVersion(version);
        return new IOSDriver(server.toURL(), options);
    }
}
