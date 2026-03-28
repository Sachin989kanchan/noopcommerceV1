package com.baseClass;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.openqa.selenium.edge.EdgeDriver;


import com.Utilities.ReadConfig;


public class BaseClass {

	ReadConfig readconfig=new ReadConfig();
	
	public String baseURL=readconfig.getApplicationURL();
	public String username=readconfig.getUsername();
	public String password=readconfig.getPassword();
	public String email=readconfig.getEmail();

    public  WebDriver driver;    

	public static Logger logger;
	
	@Parameters("browser")
	@BeforeClass
	 public void setup(String br) {

        logger = Logger.getLogger("Noopcommerce");
        PropertyConfigurator.configure("Log4j.properties");

        if (br.equalsIgnoreCase("chrome")) {
        	

        	driver = new ChromeDriver();

        }
        else if (br.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else if (br.equalsIgnoreCase("edge")) {

            EdgeOptions options = new EdgeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--remote-allow-origins=*");

            driver = new EdgeDriver(options);
        }
        else {
            throw new RuntimeException("Browser not supported: " + br);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(baseURL);


    }

	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
	@AfterMethod
	public void tearDownMethod(ITestResult result) throws IOException {

	    if (result.getStatus() == ITestResult.FAILURE) {
	        captureScreen(driver, result.getName());
	        
	    }
	    if(result.getStatus() == ITestResult.SUCCESS) {
	       
	    }
	}
	public void captureScreen(WebDriver driver, String tname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir") + "/Screenshots/" + tname + ".png");
		FileUtils.copyFile(source, target);
		System.out.println("Screenshot taken   ==>>>"+tname);
	}
	
	public String generateRandomString()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(8);
		return(generatedstring);
	}
	
	public static String generateRandomNumber() {
		String generatedString2 = RandomStringUtils.randomNumeric(4);
		return (generatedString2);
	}
	public String generateRandomEmail()
	{
	    return generateRandomString() + generateRandomNumber() + "@gmail.com";
	}

	
}
