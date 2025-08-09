package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.ProjectSpecificationMethods;

public class CheckoutPage extends ProjectSpecificationMethods{

	@FindBy(id = "first-name")
	WebElement firstName;

	@FindBy(id = "last-name")
	WebElement lastName;

	@FindBy(id = "postal-code")
	WebElement zipCode;

	@FindBy(id = "continue")
	WebElement continueButton;
	
	@FindBy(id = "cancel")
	WebElement cancelButton;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public CheckoutPage fillCheckoutInfo(String f, String l, String zip) {
	    firstName.sendKeys(f);
	    lastName.sendKeys(l);
	    zipCode.sendKeys(zip);
	    return this;
	}
	
	public CheckoutPage2 clickOnContinueButton() {
		continueButton.click();
		return new CheckoutPage2(driver);
	}
}
