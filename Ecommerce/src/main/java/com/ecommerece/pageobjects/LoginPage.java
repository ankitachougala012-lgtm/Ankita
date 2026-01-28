package com.ecommerece.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage{
 private  WebDriver driver;
	private By mail=By.id("email");
	private By pwd=By.id("passwd");
	private By bt=By.id("SubmitLogin");
	
	
	//New task
	private By cart =By.xpath("//b[.='Cart']");
	private By women =By.xpath("//a[.='Women']");
	private By dress =By.xpath("(//a[@title='Dresses'])[2]");
	private By shirt =By.xpath("(//a[.='T-shirts'])[2]");
	private By blog=By.xpath("//a[.='Blog']");
	private By searchTf=By.name("search_query");
	private By searchBt=By.xpath("//span[.='Search']");
	
	
public 	LoginPage (WebDriver driver) {
	this.driver=driver;
}

public void Logindata(String Email,String pass) {
	driver.findElement(mail).sendKeys(Email);
	driver.findElement(pwd).sendKeys(pass);
	driver.findElement(bt).click();
}
public void emailDetails(String Email) {
	driver.findElement(mail).sendKeys(Email);
}

public void passwordDetails(String pass) {
	driver.findElement(pwd).sendKeys(pass);
}
public void clickBT() {
	driver.findElement(bt).click();
}
	//New Task
public String cartText() {
	String text = driver.findElement(cart).getText();
	System.out.println("The text value is"+text);
	return text;
}
public boolean womenData() {
  return  driver.findElement(women).isDisplayed();
}
 
public boolean dressData() {
     return driver.findElement(dress).isDisplayed();
}
public boolean shirtData() {
    return driver.findElement(shirt).isDisplayed();
}	
	
public boolean blogData() {
    return driver.findElement(blog).isDisplayed();
}
public void verifySearchBt() {
	WebElement element = driver.findElement(searchBt);
	if(element.isDisplayed()) {
		System.out.println("Serach button is displayed");
		if(element.isEnabled()) {
			System.out.println("search button is enabled");
		}
		else {
			System.out.println("search button diabled");
		}
	
	}
	else {
		   System.out.println("search button is not displayed");
		}
}
public boolean verifySearchField() {
	return driver.findElement(searchTf).isDisplayed();
}
}



