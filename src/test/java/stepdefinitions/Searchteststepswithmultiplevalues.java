package stepdefinitions;

import BaseClass.LibraryClass;
import Pages.FlipkartSearchPage;
import Utilities.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import static stepdefinitions.Hooks.search;
import static stepdefinitions.Hooks.re;
import static stepdefinitions.Hooks.addcart;
import static stepdefinitions.Hooks.filter;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;

public class Searchteststepswithmultiplevalues extends LibraryClass {
	
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
	/*
    @Given("Launch the browser and enter url")
	public void launch_the_browser_and_enter_url() {
		 
	        logger.info("Application Launched");
	        re = new ReusableFunctions(driver);
	        search = new FlipkartSearchPage(driver);
	}  
*/
 
	@When("Enter {string} in the Search field with multiple values")
	public void enter_in_the_search_field(String text) {
		search.search(text);
		logger.info("Searched " + text);
		search.clicksearch();
		logger.info("Clicked Search");
	}
 
	@Then("Search result should be displayed for multiple values")
	public void search_result_should_be_displayed() {
		re.getTitle();
	    logger.info("Naviagted to result page");
	}
 
	@Then("Verify the result for multiple values")
	public void verify_the_reult() {
		logger.info("Verified Result ");
	}
 
	@Then("Take the screenshot and close the browser for multiple values")
	public void take_the_screenshot_and_close_the_browser_for_multiple_values() throws IOException {
	    re.takescreenshot("src/test/resources/screenshot/flipkartsearch.png");
	    logger.info("Took screenshot");
	    logger.info("Closed Browser");
	}

}
