package stepdefinitions;
import java.io.IOException;

import java.time.Duration;
import java.util.NoSuchElementException;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
 
import BaseClass.LibraryClass;
import Pages.FlipkartFilterPage;
import Pages.FlipkartResultPage;
import Pages.FlipkartSearchPage;
import Pages.addcartpage;
import Utilities.ReusableFunctions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static stepdefinitions.Hooks.search;
import static stepdefinitions.Hooks.re;
import static stepdefinitions.Hooks.addcart;
import static stepdefinitions.Hooks.filter;

public class FilpkartSearchteststeps extends LibraryClass {
	
    
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
	
    @Given("Launch the browser and enter url")
	public void Launch_the_browser_and_enter_url() {
		          // ✅ Then read URL and open
	        logger.info("Application Launched");
	       /* re = new ReusableFunctions(driver);
	        search = new FlipkartSearchPage(driver);
	        addcart=new addcartpage(driver);
	        filter = new FlipkartFilterPage(driver);
	        */

	}
	
 
	@When("Enter text in the Search field")
	public void enter_text_in_the_search_field() {
		search.search("Mobiles");
		logger.info("Searched Mobiles");
		search.clicksearch();
		logger.info("Clicked Search");
	}
	@Then("Search result should get displayed")
	public void search_result_should_get_displayed() {
	    re.getTitle();
	    logger.info("Naviagted to result page");
	}
 
	
	@Then("Take screenshot")
	public void take_screenshot() throws IOException {
		re.takescreenshot("src/test/resources/screenshot/flipkartsearch.png");
		logger.info("Took screenshot");
	}

	@Then("Apply filter to the result")
	public void apply_filter_to_the_result() throws InterruptedException {
		filter.eleclick();
		logger.info("Applied filter");
	   
	}

	@Then("select first result")
	public void select_first_result() {
	   
	   logger.info("Selected first result");
	}

	@Then("click on add to cart")
	public void click_on_add_to_cart() {
		addcart.addprod();
		logger.info("Added to cart");
	  
	}

	@Then("click on place order")
	public void click_on_place_order() {
		logger.info("Place Order is clicked");
	}
	@Then("Take screenshot and close browser")
	public void take_screenshot_and_close_browser() throws IOException {
	 re.takescreenshot("src/test/resources/screenshot/flipkartaddedcart.png"); 
	 
	}





}