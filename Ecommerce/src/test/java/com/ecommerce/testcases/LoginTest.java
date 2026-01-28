package com.ecommerce.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.baseTest.BaseTest;
import com.ecommerece.pageobjects.LoginPage;

public class LoginTest extends BaseTest{

		
	@Test
	public void emptyDetails() {
	lp.Logindata(" "," ");
	}
	@Test
	public void InvaliDetails() {
		lp.emailDetails("abc");
		lp.passwordDetails("123");
	}
	
}
