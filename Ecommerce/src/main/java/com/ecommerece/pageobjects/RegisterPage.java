package com.ecommerece.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	WebDriver driver;
	By mail=By.id("email_create");
	By cbt=By.id("SubmitCreate");
    By gender=By.id("id_gender2");
	By fn=By.id("customer_firstname");
	By ln=By.id("customer_lastname");
	By pwd=By.id("passwd");
	By bt=By.id("submitAccount");
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
	}
	public void createDetails(String Em) {
		driver.findElement(mail).sendKeys(Em);
		driver.findElement(cbt).click();
	}
	public void  registerDetails(String FN,String LN, String pass) {
		
		//driver.findElement(gender).click();
		driver.findElement(fn).sendKeys(FN);
		driver.findElement(ln).sendKeys(LN);
		driver.findElement(pwd).sendKeys(pass);
		driver.findElement(bt).click();
	}
	public void first(String FN) {
		driver.findElement(fn).sendKeys(FN);
	}
	public void last(String LN) {
		driver.findElement(ln).sendKeys(LN);
	}
	public void Bclick() {
		driver.findElement(bt).click();
	}
	public void password(String pass) {
		driver.findElement(pwd).sendKeys(pass);
	}
}
