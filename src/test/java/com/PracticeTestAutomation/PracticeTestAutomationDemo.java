package com.PracticeTestAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.PracticeTest.Login;

import Library.Reusability;
import Utility.Helper;

public class PracticeTestAutomationDemo {
	public WebDriver driver;
	@Test
	public void CheckValidUser()
	{
		WebDriver driver = Helper. startBrowser("Chrome", " https://practicetestautomation.com/practice-test-login/");
		Reusability.capturedSceenShot(driver, "Step1. Login to Application");
		Login loginPageEasyCal= PageFactory.initElements(driver, Login.class);
		loginPageEasyCal.login_practice("student" , "Password123");
		
		Reusability.capturedSceenShot(driver, "Step2. Logout of the Application");
		
	}


}
