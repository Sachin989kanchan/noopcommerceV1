package com.testCases.registration;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.baseClass.BaseClass;
import com.pageObjects.RegistrationPage;

public class TC_REG001 extends BaseClass {

	SoftAssert softAssert;
	
	@BeforeMethod
	public void softAssert() {
		softAssert=new SoftAssert();
	}
	
	
	@Test
	public void TC_REG_001()
	{
		RegistrationPage rp=new RegistrationPage(driver);
		rp.registerLink();
		logger.info("Clicked on register link");
		rp.Male();
		logger.info("Clicked on Male link");
		rp.eneterFirstName("Nitin");
		logger.info("First Name Enetered");
		rp.enetrLastName("Malhotra");
		logger.info("Last Name Enetered");
		String email=generateRandomString()+generateRandomNumber()+"@gmail.com";
		rp.enetrEmail(email);
		logger.info("Email Enetered");
		
		rp.enetrPassword("test@1234a");
		logger.info("password entered Enetered");
		rp.enterConfrimPassword("test@1234a");
		logger.info("confirm password entered ");
		rp.register();
		logger.info("Submit button clicked");
		
        // --------- Registration Validation ---------
		
		String actualText=rp.getRegistrationCompleted();
		logger.info("Successful message :"+actualText);
		softAssert.assertEquals(actualText,"Your registration completed","Failed- Unsuccesfull Registration");
		
		
		
		
		
		softAssert.assertAll();  
        
        //-------------
        
	}

	
	
	
}
