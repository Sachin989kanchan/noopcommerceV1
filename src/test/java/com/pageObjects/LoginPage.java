package com.pageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {


	 WebDriver driver;
     public LoginPage( WebDriver driver)
     {
    	this.driver=driver; 
    	PageFactory.initElements(driver,this);
     }
 	public static Logger logger=LogManager.getLogger("LoginPage");
 	

     @FindBy(xpath="//a[normalize-space()='Log in']")
     WebElement logIn_link;
     
     @FindBy(name="Email") 
     WebElement email;
     
     @FindBy(xpath="//input[@id='Password']") 
     WebElement password;
     @FindBy(xpath="//a[normalize-space()='Log out']")
     WebElement logOut;
     
     public void logIn() {
    	 logIn_link.click();
 		logger.info("login link clicked");

	}
     public void email(String txtname) {
    	 email.sendKeys(txtname);
 		logger.info("Email entered ="+txtname);

	}
     public void password(String txtpassword)
     {
    	 password.sendKeys(txtpassword);
 		 logger.info("Password entered");

     }
     @FindBy(xpath="//button[normalize-space()='Log in']") 
     WebElement logIn_submit;
     
    public void register_btn() {
    	logIn_submit.click();
		logger.info("login button clicked");

	}
     
     
     public boolean isLogoutDisplayed() {
    	    try {
    	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	        wait.until(ExpectedConditions.visibilityOf(logOut));
    	        return logOut.isDisplayed();
    	    } catch (NoSuchElementException  e) {
    	        return false;
    	    }
    	}
public void loggedout()
{
	logOut.click();
}

     
     
     
     
     
     
     
     
     
}
