package stepdefinitions;

import BaseClass.LibraryClass;
import Pages.FlipkartFilterPage;
import Pages.FlipkartResultPage;
import Pages.FlipkartSearchPage;
import Pages.addcartpage;
import Utilities.ReusableFunctions;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends LibraryClass {
	public static FlipkartSearchPage search;
    public static FlipkartFilterPage filter;
    public static FlipkartResultPage result;
    public static addcartpage addcart;
    public static ReusableFunctions re;
	@Before
	public void setUp() {
		loadConfig();
	    initializeBrowser();
	    openApplication();
	    re = new ReusableFunctions(driver);
        search = new FlipkartSearchPage(driver);
        result = new FlipkartResultPage(driver);
        filter = new FlipkartFilterPage(driver);
        addcart = new addcartpage(driver);
	}

	@After
	public void tearDown() {
	    closeBrowser();
	}

	

}
