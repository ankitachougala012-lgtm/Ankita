package com.ecommerce.baseTest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.BrowserManger;
import com.ecommerce.utils.AccessProFiles;
import com.ecommerece.pageobjects.LoginPage;
import com.ecommerece.pageobjects.RegisterPage;

public class BaseTest {
private	WebDriver driver;
protected LoginPage lp;
protected RegisterPage rp;
private AccessProFiles propFile;
@BeforeMethod
public void precondition() throws IOException {
	BrowserManger manager=new BrowserManger();
	driver=manager.browserInIt("chrome");
	driver.manage().window().maximize();
	propFile=new AccessProFiles();
	String im = propFile.prop.getProperty("wait");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(im)));
	driver.manage().deleteAllCookies();
	String url = propFile.prop.getProperty("testurl");
     driver.get(url);
	lp=new LoginPage(driver);
	//rp=new RegisterPage(driver);
}
@AfterMethod
public void postcondition() {
	driver.quit();
}
}
