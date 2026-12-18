package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class MyProfilePage extends BasePage{
	
	private By openProfileBtn =
			By.xpath("//button[@aria-label='Open profile menu']");
	
	private By viewUpdateProfile = 
			By.xpath("//a[text()='View & Update Profile']");
	private By uploadResume = 
			By.xpath("//input[@id='attachCV']");
	
	public MyProfilePage (WebDriver driver) {
		super(driver);
	}
	
	public void openProfile(WebDriver driver) throws InterruptedException {
		click(openProfileBtn);
//		driver.navigate().refresh();
//		Thread.sleep(2000);
	}
	public void viewUpdate_Profile() {
		click(viewUpdateProfile);
	}
	public void uploadFile(String filePath) {
		type(uploadResume, filePath);
	}
	public void scrollToUploadResume() {
		scroll(uploadResume);
	}
	
}
