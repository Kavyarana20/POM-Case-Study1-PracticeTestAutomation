package com.PracticeTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login {
	WebDriver driver;
	public Login (WebDriver driver)
	{
		this.driver= driver;
	}
	@FindBy (id= "username")
	WebElement username;
	
	@FindBy (name= "password")
	WebElement password;
	
	@FindBy (xpath= "/html/body/div/div/section/section/div[1]/button")
	WebElement loginbtn;
	
	public void login_practice(String uname, String pass)
	{
		username.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}

}
