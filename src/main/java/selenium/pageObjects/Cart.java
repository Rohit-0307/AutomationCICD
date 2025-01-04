package selenium.pageObjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import selenium.abstractComponents.AbstractComponents;

public class Cart extends AbstractComponents{
	WebDriver driver;
	
	public Cart(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//div[@class='cartSection']/h3")
	List<WebElement> cartItems;
	
	@FindBy(xpath="//li[@class='totalRow']/button")
	WebElement checkout;
	
	public List<WebElement> cartItemsList() {
		
		return cartItems;
	}
	
	public Boolean checkItem(String productName) {
		Boolean m=cartItemsList().stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
		return m;
		
	}
	
	public Checkout proceedToCheckout() {
		checkout.click();
		Checkout ch=new Checkout(driver);
		return ch;
	}

}
