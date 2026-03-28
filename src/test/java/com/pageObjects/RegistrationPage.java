package com.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
	
     WebDriver driver;
     public RegistrationPage( WebDriver driver)
     {
    	this.driver=driver; 
    	PageFactory.initElements(driver,this);
     }
     
    @FindBy(xpath="//a[normalize-space()='Register']")
    WebElement RegisterLink;
    
    @FindBy(id="gender-male")
    WebElement MaleLink;
    
    @FindBy(id="gender-female")
    WebElement FeMaleLink;
    
    @FindBy(id="FirstName")
    WebElement FirstName;
    
    @FindBy(id="LastName")
    WebElement LastName;
    
    @FindBy(id="Email") 
    WebElement email;
    
    @FindBy(xpath="//input[@id='Password']") 
    WebElement password;
   
    @FindBy(xpath="//input[@id='ConfirmPassword']") 
    WebElement confirmPassword;
    
    @FindBy(xpath="//button[@id='register-button']")
    WebElement Register;
    
    @FindBy(xpath="//div[@class='result']") 
    WebElement yourRegistrationCompleted;
    
    @FindBy(id="FirstName-error") 
    WebElement firstNameIsRequired;
    
    public void registerLink() {
		
    	RegisterLink.click();
	}
   
    public void Male() {
    	MaleLink.click();
	}
    
    public void Female() {
    	FeMaleLink.click();
	}

    public void eneterFirstName(String txtfirstname) {
    	
    	FirstName.sendKeys(txtfirstname);
	}
    
    public void enetrLastName(String txtlastname ) {
    	LastName.sendKeys(txtlastname);
	}
    
    public void enetrEmail(String txtEmail) {
		email.sendKeys(txtEmail);
	}
    
    
    public void enetrPassword(String txtpassword) {
    	password.sendKeys(txtpassword);
	}
    
    public void enterConfrimPassword(String txtconfirmPassword) {
    	confirmPassword.sendKeys(txtconfirmPassword);
	}
     
    public void register() {
		Register.click();
	}
    
    @FindBy(xpath="//a[normalize-space()='Log out']")
    WebElement logOut;
    
    public String getRegistrationCompleted()
    {
    
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOf(yourRegistrationCompleted));
    	return	yourRegistrationCompleted.getText();
    }
   
    public void logout()
    {
    	logOut.click();
    }
    
    @FindBy(xpath="//a[normalize-space()='Log in']") 
    WebElement loginLink;
    
    public String login() {
		return loginLink.getText();
	}
    
    public void selectGender(String gender) {

        if(gender.equalsIgnoreCase("male")) {
            MaleLink.click();
        }
        else if(gender.equalsIgnoreCase("female")) {
            FeMaleLink.click();
        }
    }

    public boolean isRegistrationSuccessful()
    {
        try {
            return yourRegistrationCompleted.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstNameError()
    {
    	return firstNameIsRequired.getText();
    }
    
    
    
    
    
    
    
    
    
    
    
}
