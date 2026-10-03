package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import Utilities.DriverFactory;

public class BaseTest {
	
	protected static WebDriver driver;
	
	@BeforeSuite
	public void setUp() {
		driver = DriverFactory.createDriver();
		driver.get("https://www.naukri.com/");
	}
	
	@AfterSuite
	public void tearDown() {
		
		if(driver != null) {
			driver.quit();
		}
	}

}
