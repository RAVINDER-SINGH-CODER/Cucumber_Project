package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.JavascriptExecutor;

public class BasePage {
    protected WebDriver driver;
    protected Wait<WebDriver> wait;
    
    //this driver is equal to driver
    public BasePage(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    	
    	//set wait time to 5 seconds
    	this.wait = new WebDriverWait(driver,Duration.ofSeconds(5));
    }
    //utility method to open a new tab in the same browser
    public void openNewTabInSameBroswer() {
    	driver.switchTo().newWindow(WindowType.TAB);
    }
    //utility method to open a new tab in the another browser
    public void openNewTabInDifferentBrowser() {
    	driver.switchTo().newWindow(WindowType.WINDOW);
    }
    
    //Utility method to wait for visibility of an element
     public WebElement waitForVisibility(WebElement element) {
    	 return  wait.until(ExpectedConditions.visibilityOf(element));
     }
    //Uitility method to wait  for presence of an element
    public void waitForPresenceOfElement(By element) {
    	 wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(element));
    }
    
    //Utility method to wait for clickability of an element
    public void waitForClickability(WebElement element) {
    	 wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    //scroll to view if needed
    public void scrollElementToView(WebElement element) {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].scrollIntoView(true);",element);
    	
    }
     
}
