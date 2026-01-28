package com.ecommerce.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserManger {
 private WebDriver driver;
 public WebDriver browserInIt(String browserName) {
	 browserName=browserName.toLowerCase();
	 switch(browserName) {
	 case "chrome":
		 driver=new ChromeDriver();
		 break;
	 case "firefox":
		 driver=new FirefoxDriver();
		 break;
	 case "Edge":
		 driver=new EdgeDriver();
		 break;
		 default:
			 System.out.println("**Invalid browser used");
	 }

	 return driver;
 }
}
