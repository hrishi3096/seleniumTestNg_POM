package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LoginPage extends BasePage{

	private By login_btn =
			By.id("login_Layer");
	
	private By username = 
			By.xpath("//input[@aria-label='Email ID / Username']");
	
	private By password = 
			By.xpath("//input[@aria-label='Password']");
	
	private By login_submit =
			By.xpath("//button[text()='Login']");
	
	public LoginPage(WebDriver driver) {
		super(driver);

	}
	public void clickLogin() {
		click(login_btn);
	}
	public String enterUsername(String usernameValue) {
		type(username, usernameValue);
		return null;
		
	}
	public String enterPassword(String passwordValue) {
		type(password, passwordValue);
		return passwordValue;
		
	}
	public void clickLoginSubmit() {
		click(login_submit);
	}

}
