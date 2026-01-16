package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.Library;

public class LoginSteps {
	
	WebDriver driver;

    @Given("user open the browser")
    public void user_open_the_browser() {
        //DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
    }

    @Given("Navigate to URL")
    public void navigate_to_url() {
        String url = ConfigReader.get("url");
        driver.navigate().to(url);
        try {
        Thread.sleep(3000);
        }catch(Exception e) {
        	
        }
    }


	@When("user enters search keyword {string}")
	public void user_enters_search_keyword(String string) throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		WebElement el = Library.getObject(driver, locators.PageObjects.googlesearchpage.gsearchbox, "q");
        try {
			el.sendKeys(string);
	        Library.pressEnter(driver, el);
	        Library.waitForSeconds(driver, 5);
        }catch(Exception e) {    
	    //throw new io.cucumber.java.PendingException();
        }
	}

	@When("user clicks on the search button")
	public void user_clicks_on_the_search_button() {
		System.out.println("Result Appeared");
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}

	@Then("user should see search results related to {string}")
	public void user_should_see_search_results_related_to(String string) {
		System.out.println("Result Appeared");
	    // Write code here that turns the phrase above into concrete actions
	   // throw new io.cucumber.java.PendingException();
	}


	
}
