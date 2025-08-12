package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.ReusableFunctions;

public class FlipkartFilterPage {
	private WebDriver driver;
	ReusableFunctions re;
	
	public FlipkartFilterPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	  @FindBy(xpath="//label[@class='tJjCVx _3DvUAf']//div[text()=\"Apple\"]")
	    WebElement filterbyBrand;
	  
	  @FindBy(xpath="//div[text()='4★ & above']")
	  WebElement filterbyrating;
	  
	  @FindBy(xpath="//div[@data-id='MOBH4DQFYKJHESFG']")
	  WebElement filteredproduct;
	  
	  @FindBy(xpath="//div[@data-id='MOBH4DQFYKJHESFG']")
	  WebElement filteredproduct1;
	  
	  public void eleclick() throws InterruptedException {
		  re=new ReusableFunctions(driver);
		  re.waitForElementToBeVisible(filterbyBrand);
		  re.clickElement(filterbyBrand);
		  re.scrolldown(filterbyrating);
		  re.waitForElementToBeVisible(filterbyrating);
		  re.clickElement(filterbyrating);
		  Thread.sleep(2000);
		  filteredproduct.click();
		  re.switchToLatestWindow();
		 // re.windowhandlingchild(filteredproduct,filteredproduct1);
		  Thread.sleep(2000);
		  
		  //re.clickElement(filteredproduct);
	  }
	  
	  
}
