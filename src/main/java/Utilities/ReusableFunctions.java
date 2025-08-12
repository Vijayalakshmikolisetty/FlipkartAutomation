package Utilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableFunctions {
	WebDriver driver;
	 
    public ReusableFunctions(WebDriver driver) {
        this.driver = driver;
    }
// wait for visiblity
    public void waitForElementToBeVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void waitforclickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

   //click the element
    public void clickElement(WebElement element) {
    	
        waitForElementToBeVisible(element);
       
        element.click();
    }

    //enter text
    public void enterText(WebElement element, String text) {
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    public void takescreenshot(String path) throws IOException {
    	TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
 
        // Now copy the screenshot to desired location using copyFile method
        FileUtils.copyFile(src, new File(path));
    }

    public void scrolldown(WebElement element) throws InterruptedException {
 
		   JavascriptExecutor js =(JavascriptExecutor)driver;
		   js.executeScript("window.scrollBy(0,500)");
		   Thread.sleep(5000);
		   
    }

   // public void windowhandling(String element) {
    	 public void windowhandling() {
    	//driver.findElement(By.xpath(element)).click();
		   String mainWindow = driver.getWindowHandle();
		   System.out.println(mainWindow);
		   Set<String> allWindows = driver.getWindowHandles();
		   for (String window : allWindows) {
			   driver.switchTo().window(window);
            System.out.println("Switched to new window: " + driver.getTitle());
		   }
		   driver.switchTo().window(mainWindow);
    }
    	 public void switchToLatestWindow() {
    		    Set<String> allWindows = driver.getWindowHandles();
    		    for (String window : allWindows) {
    		        driver.switchTo().window(window);
    		    }
    		}

    public void windowhandlingchild(WebElement element,WebElement element1) {
    	element.click();
		   String mainWindow = driver.getWindowHandle();
		   new WebDriverWait(driver,Duration.ofSeconds(10)).until(driver->driver.getWindowHandles().size()>1);
		   
		   
		   Set<String> allWindows = driver.getWindowHandles();
		   for (String window : allWindows) {
			   if(!window.equals(mainWindow)) {
				   driver.switchTo().window(window);
				   //WebElement resultText=new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(element1));
			       element1.click();
			   
           // System.out.println("The phone in first is : " + resultText.getText());
		   }
			   }
		   
    }
    
   
	public void alerthandling(String value) throws InterruptedException {
    	 Alert alert = driver.switchTo().alert();
		   Thread.sleep(4000);
		   alert.sendKeys(value);
		   alert.accept();
    }
    public void getTitle() {
        System.out.println( driver.getTitle());;
    }
 

}