package base;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

	protected WebDriver driver;
	
	public BasePage(WebDriver driver) {
		
		this.driver = driver;
	}
	public void click(By locator) {
		driver.findElement(locator).click();
	}
	public void type(By locator, String text) {
		driver.findElement(locator).sendKeys(text);
	}
	public String getText(By locator) {
		driver.findElement(locator).getText();
		return null;
		
	}
	public void screenshot() throws IOException {
		TakesScreenshot scrn = (TakesScreenshot) driver;
		File source = scrn.getScreenshotAs(OutputType.FILE);
		File target = new File("Screenshot.png");
		FileUtils.copyFile(source, target);
		
	}
	public void scroll(By locator) {
		JavascriptExecutor js =(JavascriptExecutor)driver;
		WebElement element =driver.findElement(locator);
		js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", element);
	}
	
}
