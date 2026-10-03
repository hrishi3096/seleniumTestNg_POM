package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void loginTest() throws InterruptedException {
		 LoginPage loginpge =new LoginPage(driver);
		 loginpge.clickLogin();
		 loginpge.enterUsername("hrishikeshg3096@gmail.com");
		 loginpge.enterPassword("@Hrishi3004");
		 loginpge.clickLoginSubmit();
		 Thread.sleep(5000);
	}
	
	

}
