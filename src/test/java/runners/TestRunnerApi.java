package runners;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features = "src/test/resources/features/api",
		glue = "stepdefs.api,hooks",
		plugin = {"pretty", "html:target/cucumber-api-report.html"},
		tags = "@api"
		)
public class TestRunnerApi extends AbstractTestNGCucumberTests {

}
