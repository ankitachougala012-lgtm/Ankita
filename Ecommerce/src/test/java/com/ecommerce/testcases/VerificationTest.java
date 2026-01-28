package com.ecommerce.testcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.ecommerce.baseTest.BaseTest;

public class VerificationTest extends BaseTest{
@Test	
public void vCart() {
	String expectedText="Cart";
	String actualText=lp.cartText();
	Assert.assertEquals(actualText, expectedText);
	Reporter.log("verification of cart is done",true);
	}
@Test
public void checkElementsDisplayed() {

	boolean ele1 = lp.blogData();
	boolean ele2 = lp.dressData();
	boolean ele3 = lp.shirtData();
	boolean ele4 = lp.womenData();
	boolean ele5 = lp.verifySearchField();
	Assert.assertTrue(ele1);
}
@Test
public void sButton() {
	lp.verifySearchBt();
}
}
