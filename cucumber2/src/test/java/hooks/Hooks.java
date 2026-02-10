package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import base.DriverFactory;
import utils.ScreenshotUtil;

public class Hooks {

    // Capture screenshot after every step
    @AfterStep
    public void takeScreenshotAfterStep(Scenario scenario) {
        // Replace spaces with underscores for file names
        String name = scenario.getName().replaceAll(" ", "_");
        ScreenshotUtil.capture(DriverFactory.getDriver(), name);
    }
    
    @AfterStep
    public void takeScreenshotAfterStep1(Scenario scenario) {
        if (scenario.isFailed()) {
            String name = scenario.getName().replaceAll(" ", "_");
            ScreenshotUtil.capture(DriverFactory.getDriver(), name);
        }
    }


    // Quit driver after scenario
    @After
    public void tearDown() throws InterruptedException {
        DriverFactory.quitDriver();
    }
}
