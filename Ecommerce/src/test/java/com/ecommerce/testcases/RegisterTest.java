package com.ecommerce.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.baseTest.BaseTest;
import com.ecommerece.pageobjects.RegisterPage;

public class RegisterTest extends BaseTest {

  
  @Test
  public void createEmpty() {
	 rp.createDetails("ankitachougala012@gmail.com");
	 //rp.registerDetails(" ", " ", " ");
	  
  }
  @Test
  public void InvalidDetails() {
	  rp.first("ank");
	  rp.last("xyz");
	  rp.password("123");
  }

}
