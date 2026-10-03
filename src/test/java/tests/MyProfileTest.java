package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.MyProfilePage;

public class MyProfileTest extends BaseTest{
	
	@Test
	public void upload_File() throws InterruptedException {
		MyProfilePage myprofilepge = new MyProfilePage(driver);
		myprofilepge.openProfile();
		myprofilepge.viewUpdate_Profile();
		myprofilepge.uploadFile("D:\\Hrishi Documents\\Hrishikesh_Gaikwad_Resume.pdf");
		Thread.sleep(5000);
	}

}
