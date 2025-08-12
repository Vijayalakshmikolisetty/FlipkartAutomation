package TestCases;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import BaseClass.LibraryClass;
import Pages.FlipkartResultPage;
import Pages.FlipkartSearchPage;
import Utilities.ReusableFunctions;

public class FlipkartResultTest extends LibraryClass {
	ReusableFunctions re;
    FlipkartSearchPage search;
    FlipkartResultPage result;
    
    @BeforeTest
    public void openapp() {
    	initializeBrowser();
    	openApplication("https://www.flipkart.com/");
    	re=new ReusableFunctions(driver);
    	search=new FlipkartSearchPage(driver);
    	result=new FlipkartResultPage(driver);
    	
    }
    @Test(priority=1)
    public void searchmobile() throws IOException{
    	search.search("Mobiles");
    	search.clicksearch();
    	re.takescreenshot("src/test/resources/screenshot/flipkartsearch.png");
    	
    }
    @Test(priority=2)
    public void resultclick() throws IOException{
    	
    	result.clickresult();
    	re.takescreenshot("src/test/resources/screenshot/result.png");
    	
    }
    
    @AfterTest
    public void closeapp() throws IOException{
    	re.getTitle();
    	closeBrowser();
    }
 
}
