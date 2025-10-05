package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;
import utils.ResuableMethods;

public class OrdersPage extends BasePage{

	public WebDriver driver;
	public OrdersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@class='card-body']/h5/b")
	List<WebElement> items;
	
	@FindBy(xpath="//button[@class='btn w-10 rounded']")
	List<WebElement> add;
	
	@FindBy(xpath="(//button[@class='btn btn-custom'])[3]")
	WebElement cart;
	
	
	public ResuableMethods selectItem(String product) {
		for(int i=0;i<items.size();i++) {
			if(items.get(i).getText().equalsIgnoreCase(product)) {
				add.get(i).click();
			}
			
		}
		ResuableMethods rm = new ResuableMethods(driver);
		return rm;
	}
	
	public CheckoutPage addToCart() {
		cart.click();
		CheckoutPage cp = new CheckoutPage(driver);
		return cp;
	}
	

}
