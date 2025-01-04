package selenium.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import selenium.pageObjects.Cart;
import selenium.pageObjects.Order;

public class AbstractComponents {

	WebDriver driver;
	public WebDriverWait w;
	
	@FindBy(css="button[routerlink*='cart']")
	WebElement cart;
	
	@FindBy(css="button[routerlink*='myorders']")
	WebElement order;
	
	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public Cart clickCart() {
		cart.click();
		Cart ci=new Cart(driver);
		return ci;
		
	}

	public void waitForElement(By FindObject) {
		w=new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.visibilityOfElementLocated(FindObject));
	}
	
	public void waitForElementToAppear(WebElement FindBy) {
		w=new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.visibilityOf(FindBy));
		
	}
	
	public Order clickOrder() {
		
		order.click();
		Order o=new Order(driver);
		return o;
		
	}
	
}
