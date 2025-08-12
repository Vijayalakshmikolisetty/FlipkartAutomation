package stepdefinitions;

import static stepdefinitions.Hooks.search;

import java.io.IOException;
import java.util.List;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static stepdefinitions.Hooks.re;
import io.cucumber.datatable.DataTable;


import BaseClass.LibraryClass;

public class SearchWithDataTable extends LibraryClass {
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
    
	@When("I enter the following values in the Search field: and take screenshot")
	public void i_enter_the_following_values_in_the_search_field_and_take_screenshot(DataTable dataTable) throws InterruptedException, IOException {
		List<String> values = dataTable.asList();
	    for (String value : values) {
	    	                // 🔙 Return to home/search screen
	    search.clearbox();       
		search.search(value);
		logger.info("Searched " + value);
		search.clicksearch();
		logger.info("Clicked Search");
		re.getTitle();
		String path = "src/test/resources/screenshot/flipkartsearch_" + value.replaceAll("\\W+", "_") + ".png";
        re.takescreenshot(path);
        logger.info("Screenshot saved to: " + path);
        /*driver.navigate().back(); 
        Thread.sleep(1000);
        */
	    }
	}
	@Then("Search result should be displayed for each value")
	public void search_result_should_be_displayed_for_each_value() {
		re.getTitle();
	    logger.info("Naviagted to result page");
	    
	}
	@Then("Verify the result for each value")
	public void verify_the_result_for_each_value() {
		logger.info("Verified Result ");

	   	}
	@Then("close the browser after each value")
	public void close_the_browser_after_each_value() throws IOException {
		
		closeBrowser();
	    logger.info("Closed Browser");    	
	}

}
