package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.ProjectSpecificationMethods;
import pages.CheckoutPage2;
import pages.LoginPage;

public class TotalOfMutipleItemsTest extends ProjectSpecificationMethods{

	@BeforeTest
	public void setup() throws Exception {
		readAndWritePropFile();
		sheetname="";
		testName="MutipleCartToatl Test";
		testDescription="Testing the MutipleCartToatl functionality of the application with valid and invalid details";
		testAuthor="Gopalakrishnan";
		testCategory="Smoke Testing";
	}
	
	@Test	
	public void CartfunctionTesting() throws IOException, Exception {
	
		new LoginPage(driver)
		.enterUsername(prop.getProperty("validUserName"))
		.enterPassword(prop.getProperty("validPassword"))
		.clickLoginButton()
		.addItemsToCart()
		.clickonCartPage()
		.goToCheckout()
		.fillCheckoutInfo("Gopal", "Krish", "635110")
		.clickOnContinueButton();
		
		
		double expectedItemTotal = CheckoutPage2.getTotalFromItems();
	    double displayedItemTotal = CheckoutPage2.getDisplayedItemTotal();
	    double tax = CheckoutPage2.getTax();
	    double total = CheckoutPage2.getTotalWithTax();

	    Assert.assertEquals(displayedItemTotal, expectedItemTotal, "Item total mismatch!");
	    Assert.assertEquals(total, displayedItemTotal + tax, "Total price with tax mismatch!");
		
	}
}
