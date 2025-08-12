package TestCases;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import BaseClass.LibraryClass;
import Pages.FlipkartFilterPage;
import Pages.FlipkartResultPage;
import Pages.FlipkartSearchPage;
import Pages.addcartpage;
import Utilities.ReusableFunctions;

public class AddcartTest extends LibraryClass {
	ReusableFunctions re;
	FlipkartSearchPage search;
    FlipkartResultPage result;
    FlipkartFilterPage filter;
    addcartpage addcart;
    
    
    @BeforeTest
    public void openapp() {
    	initializeBrowser();
    	openApplication("https://www.flipkart.com/");
    	re=new ReusableFunctions(driver);
    	search=new FlipkartSearchPage(driver);
    	result=new FlipkartResultPage(driver);
    	filter=new FlipkartFilterPage(driver);
    	addcart=new addcartpage(driver);
    }
    @Test(priority=1)
    public void searchmobile() throws IOException{
    	search.search("Mobiles");
    	search.clicksearch();
    	re.takescreenshot("src/test/resources/screenshot/flipkartsearch.png");
    	
    }
    @Test(priority=2)
    public void filter() throws InterruptedException {
    	filter.eleclick();
    }
    
    @Test(priority=3)
    public void placeord() {
    	addcart.addprod();
    }
    @AfterTest
    public void closeapp() throws IOException{
    	re.getTitle();
    	closeBrowser();
    }

}
