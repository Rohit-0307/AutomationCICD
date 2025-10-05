package pageObjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class PaymentPage extends BasePage{

	public WebDriver driver;
	public PaymentPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@name='coupon']")
	WebElement coupon;
	@FindBy(xpath="//button[text()='Apply Coupon']")
	WebElement apply;
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	@FindBy(css="span[class*='ng-star-inserted']")
	List<WebElement> countryName;
	@FindBy(xpath="//h1[text()=' Thankyou for the order. ']")
	WebElement message;
	@FindBy(css="a[class*='action__submit']")
	WebElement order;
	
	public void applyCoupon(String couponCode) {
		coupon.sendKeys(couponCode);
	}
	
	public void addCoupon() {
		apply.click();
	}
	
	public void selectCountry(String name) throws InterruptedException {
		country.sendKeys(name);
		Thread.sleep(3000);
		
		 for(int i=0;i<countryName.size();i++) 
		 { 
	     if(countryName.get(i).getText().equalsIgnoreCase("India")) {
				countryName.get(i).click();
		 } 
		  }
		 
	}
	public void placeOrder() {
		order.click();
	}
	
	public String successfulOrder() {
		return message.getText();
	}
	

}
