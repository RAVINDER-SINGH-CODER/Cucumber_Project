package Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utitlities.ConfigReader;

public class DriverFactory {
	private static WebDriver driver;
		
		public static void initDriver() throws IOException {
			String browser = ConfigReader.get("browser");
			
			if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("edge")){
				driver = new EdgeDriver();
					
			}
			else if(browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get(ConfigReader.get("url"));
		}
		public static WebDriver getDriver() {
			return driver;
		}
		public static void quitDriver() {
			if(driver != null) {
				driver.quit();
			}
		}

	}


