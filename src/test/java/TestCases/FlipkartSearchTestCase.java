package TestCases;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import BaseClass.LibraryClass;
import Pages.FlipkartSearchPage;
import Utilities.ReusableFunctions;

public class FlipkartSearchTestCase {
	
	public class FlipkartSearchtest extends LibraryClass {
		ReusableFunctions re;
	    FlipkartSearchPage search;
	 
	    // Constructor
	    public FlipkartSearchtest() {
	        // Do NOT initialize driver here, because it's null before @BeforeTest
	        // Initialization should happen after browser is launched
	    }
	 
	    @BeforeTest
	    public void openapp() {
	        initializeBrowser();
	        openApplication("https://www.flipkart.com/");
	        re = new ReusableFunctions(driver);
	        search = new FlipkartSearchPage(driver);
	    }
	 
	    @Test
	    public void searchmobile() {
	        search.search("Mobiles");
	        search.clicksearch(); // Remove null parameter if not required
	    }
	 
	    @AfterTest
	    public void closeapp() throws IOException {
	        re.takescreenshot("src/test/resources/screenshot/flipkartsearch.png");
	        re.getTitle();
	        closeBrowser();
	    }

	}
}