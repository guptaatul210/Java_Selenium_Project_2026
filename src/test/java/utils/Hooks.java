package utils;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before("@ui")
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After("@ui")
    public void tearDown() {
        DriverFactory.quitDriver();
    }
    
    @Before("@api")
    public void setupAPI() {
        System.out.println("API test setup (e.g., initialize RestAssured)");
    }

    @After("@api")
    public void tearDownAPI() {
        System.out.println("API test cleanup if needed");
    }
    
    @AfterStep
    public void takeScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            WebDriver driver = DriverFactory.getDriver();

            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(screenshot, "image/png", "Failed Step Screenshot");
            }
        }
    }
}
