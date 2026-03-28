package com.testCases.registration;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.baseClass.BaseClass;
import com.pageObjects.RegistrationPage;

public class PositiveTestCases extends BaseClass{

	   @Test(dataProvider="RegistrationData")
	    public void registrationDDT(String gender,
	                                String fname,
	                                String lname,
	                                String emailPrefix,
	                                String pwd,
	                                String cpwd,
	                                String exp) throws InterruptedException
	    {
	        SoftAssert softAssert = new SoftAssert();

	        RegistrationPage rp = new RegistrationPage(driver);

	        rp.registerLink();

	        // Gender
	        rp.selectGender(gender);

	        // First Name
	        rp.eneterFirstName(fname);

	        // Last Name
	        rp.enetrLastName(lname);

	        // Email (Dynamic)
	        String email = emailPrefix + generateRandomNumber() + "@gmail.com";
	        rp.enetrEmail(email);

	        // Password
	        rp.enetrPassword(pwd);

	        // Confirm Password
	        rp.enterConfrimPassword(cpwd);

	        // Click Register
	        rp.register();

	        // Validation
	        boolean actualStatus = rp.isRegistrationSuccessful();

	        boolean expectedStatus = exp.equalsIgnoreCase("Pass");

	        // Logout if success
	        if(actualStatus)
	        {
	            rp.logout();
	        }

	        softAssert.assertEquals(actualStatus, expectedStatus,
	                "Mismatch between expected and actual registration result");

	        softAssert.assertAll();
	    }
	
	
	
	@DataProvider(name = "RegistrationData")
    public String[][] getData() throws IOException {

        String path = System.getProperty("user.dir")
                + "/src/test/java/com/testData/PositiveTestCase.xlsx";

        FileInputStream fi = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(fi);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int totalRows = sheet.getPhysicalNumberOfRows(); // only rows that contain data
        int totalCols = sheet.getRow(0).getLastCellNum(); // column count from header row

        // Create temporary 2D array (max possible rows)
        String tempData[][] = new String[totalRows - 1][totalCols];

        DataFormatter formatter = new DataFormatter();

        int actualRowCount = 0;

        for (int i = 1; i < totalRows; i++) {  // start from 1 to skip header

            XSSFRow row = sheet.getRow(i);

            if (row == null) {
                continue; // skip completely empty row
            }

            boolean isRowEmpty = true;

            for (int j = 0; j < totalCols; j++) {
                if (row.getCell(j) != null &&
                        !formatter.formatCellValue(row.getCell(j)).trim().isEmpty()) {
                    isRowEmpty = false;
                    break;
                }
            }

            if (isRowEmpty) {
                continue; // skip blank row
            }

            for (int j = 0; j < totalCols; j++) {
                tempData[actualRowCount][j] =
                        formatter.formatCellValue(row.getCell(j));
            }

            actualRowCount++;
        }

        workbook.close();
        fi.close();

        // Create final sized array
        String finalData[][] = new String[actualRowCount][totalCols];

        for (int i = 0; i < actualRowCount; i++) {
            for (int j = 0; j < totalCols; j++) {
                finalData[i][j] = tempData[i][j];
            }
        }

        return finalData;
    }

	
	
	
}
