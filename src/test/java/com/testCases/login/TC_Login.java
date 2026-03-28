package com.testCases.login;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.baseClass.BaseClass;
import com.pageObjects.LoginPage;

public class TC_Login extends BaseClass {
	SoftAssert softAssert;
	@BeforeMethod
	public void setupSoftAssert() {
	    softAssert = new SoftAssert();
	}

	@Test
	public void loginWithValidaCredential()
	{
		LoginPage lp=new LoginPage(driver);
	    logger.info("======== STARTING TEST  ========");
	    lp.logIn();
		lp.email(email);
		lp.password(password);
		lp.register_btn();

		softAssert.assertTrue(
		        lp.isLogoutDisplayed(),
		        "Login Failed - Logout link not visible"
		);
		
	softAssert.assertAll();			
	}
	
	
}
