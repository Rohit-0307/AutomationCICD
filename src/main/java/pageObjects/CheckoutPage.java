package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class CheckoutPage extends BasePage {

	public WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="(//span[@class='value'])[1]")
	WebElement sub;
	
	@FindBy(xpath="(//span[@class='value'])[2]")
	WebElement tot;
	
	@FindBy(xpath="//button[contains(text(),'Checkout')]")
	WebElement checkout;
	
	public String getSubtotal() {
		return sub.getText();
	}
	
	public String getTotal() {
		return tot.getText();
	}

	public PaymentPage goToCheckout() {
		checkout.click();
		PaymentPage pp = new PaymentPage(driver);
		return pp;
	}
}
