package tests;

import java.io.IOException;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.MyProfilePage;

public class MyProfileTest extends BaseTest{
	
	@Test
	public void upload_File() throws InterruptedException, IOException {
		MyProfilePage myprofilepge = new MyProfilePage(driver);
		myprofilepge.openProfile(driver);
		myprofilepge.viewUpdate_Profile();
		myprofilepge.scrollToUploadResume();
		Thread.sleep(2000);
		myprofilepge.uploadFile("C:\\Users\\Dell\\Desktop\\new documents\\Hrishikesh Gaikwad_latest_Resume.pdf");
		Thread.sleep(5000);
		myprofilepge.screenshot();
	}

}
