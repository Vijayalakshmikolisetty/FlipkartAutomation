package Pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;

import Utilities.ReusableFunctions;

public class addcartpage {
	private WebDriver driver;
	ReusableFunctions re;
	
	
	public addcartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//button[@class='QqFHMw vslbG+ In9uk2']")
	WebElement addcartbtn;
	
	@FindBy(xpath="//button[@class='QqFHMw zA2EfJ _7Pd1Fp']")
	WebElement placeorderbtn;
	
	public void addprod(){
		re=new ReusableFunctions(driver);
		re.clickElement(addcartbtn);
		re.clickElement(placeorderbtn);
		//re.windowhandlingchild(addcartbtn,placeorderbtn);
		
	}
	
}
