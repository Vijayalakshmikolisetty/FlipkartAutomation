package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import Utilities.ReusableFunctions;

public class FlipkartResultPage  {
	private WebDriver driver;
	ReusableFunctions re;

	
	@FindBy(xpath="//div[.='CMF by Nothing Phone 2 Pro (White, 128 GB)']")
	WebElement firstsearch;
	
	public FlipkartResultPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void clickresult() {
		re=new ReusableFunctions(driver);
		re.waitforclickable(firstsearch);
		firstsearch.click();

}
}
