package Pages;

import java.io.IOException;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import BaseClass.LibraryClass;
import Utilities.ReusableFunctions;

public class FlipkartSearchPage {
	


	private WebDriver driver;

	ReusableFunctions re;

    @FindBy(xpath = "//input[@name='q' and @type='text']")

    WebElement searchBox;
 
    @FindBy(xpath = "//button[@type='submit']")

    WebElement searchbutton;
 
    @FindBy(css = "button._2KpZ6l._2doB4z")

    WebElement closeLoginPopup;
    
    @FindBy(xpath="//label[@class=\"tJjCVx _3DvUAf\"]//div[text()=\"Apple\"]")
    WebElement filter;
 
    public FlipkartSearchPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

    }
 

    public void closePopupIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(closeLoginPopup));
            closeLoginPopup.click();
            System.out.println("Login popup closed successfully.");
        } catch (Exception e) {
            System.out.println("Login popup not present or already closed.");
        }
    }
   public void clearbox() throws InterruptedException {
	   searchBox.clear();
	   Thread.sleep(3000);
   }
    public void search(String text) {

        closePopupIfPresent();
        searchBox.click();
        searchBox.sendKeys(text);
        
    }
 
    public void clicksearch() {

        try {

        	re = new ReusableFunctions(driver);

        	re.waitforclickable(searchbutton);

            searchbutton.click();

        } catch (NoSuchElementException e) {

            System.out.println("Search button not found.");

        } catch (ElementNotInteractableException e) {

            System.out.println("Search button found but not interactable.");

        }

    }
}
 
