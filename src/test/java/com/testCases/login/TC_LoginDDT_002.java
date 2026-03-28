package com.testCases.login;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.baseClass.BaseClass;
import com.pageObjects.LoginPage;
import com.Utilities.XLUtils;

public class TC_LoginDDT_002 extends BaseClass
{

	@Test(dataProvider="LoginData")
	public void loginDDT(String user,String pwd,String exp) throws InterruptedException
	{
		
        SoftAssert softAssert = new SoftAssert();

		LoginPage lp=new LoginPage(driver);
	    lp.logIn();
	    lp.email(user);
	    lp.password(pwd);
	    lp.register_btn();
		
	    boolean actualStatus = lp.isLogoutDisplayed();
        boolean expectedStatus = exp.equalsIgnoreCase("Pass");

        // Logout if login successful
        if(actualStatus)
        {
            lp.loggedout();
           

        }

        softAssert.assertEquals(actualStatus, expectedStatus,
                "Mismatch between expected and actual login result");

        softAssert.assertAll();
	}
	
	@DataProvider(name="LoginData")
	String [][] getData() throws IOException
	{
		String path=System.getProperty("user.dir")+"/src/test/java/com/testData/LoginDDT.xlsx";
		
		int rownum=XLUtils.getRowCount(path, "Sheet1");// counting row from excelsheet
		int colcount=XLUtils.getCellCount(path,"Sheet1",1);//counting column from excelsheet
		
		String logindata[][]=new String[rownum][colcount];
		
		for(int i=1;i<=rownum;i++)// loop for row
		{
			for(int j=0;j<colcount;j++)// loop for column
			{
				logindata[i-1][j]=XLUtils.getCellData(path,"Sheet1", i,j);//1 0
			}
				
		}
	return logindata;
	}

	
	
}
