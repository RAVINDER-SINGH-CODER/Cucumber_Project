package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
public class GitTesNGDemo {
 @Test
 public void method1() {
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://www.google.com");
	 driver.close();
 }
}
