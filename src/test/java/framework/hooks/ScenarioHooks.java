package framework.hooks;

import framework.core.DriverFactory;
import framework.core.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScenarioHooks {
    @Before
    public void setUp() throws Exception { DriverManager.set(DriverFactory.create()); }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.get() != null) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.get()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
            try {
                Path dir = Path.of("target", "screenshots"); Files.createDirectories(dir);
                Files.write(dir.resolve(scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "-") + ".png"), screenshot);
            } catch (Exception ignored) {}
        }
        DriverManager.quit();
    }
}
