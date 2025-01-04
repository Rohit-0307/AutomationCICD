package selenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenium.abstractComponents.AbstractComponents;

public class Checkout extends AbstractComponents {
	
	WebDriver driver;

	public Checkout(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	

	By w=By.cssSelector("//span[@class='ng-star-inserted']/i");
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement enterCountry;
	
	@FindBy(xpath="//span[@class='ng-star-inserted']")
	List<WebElement> countries;
	
	@FindBy(xpath="//a[@class='btnn action__submit ng-star-inserted']")
	WebElement order;
	
	@FindBy(xpath="//h1[@class='hero-primary']")
	WebElement success;
	
	public void enterCountry(String countryName) throws InterruptedException {
		enterCountry.sendKeys(countryName);
		Thread.sleep(5000);
	}
	
	public List<WebElement> getCountry() {
		return countries;
	}
	
	
	public void selectCountry() {
		WebElement selCountry=getCountry().stream().filter(f->f.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		selCountry.click();
	}
	
	public void placeOrder() {
		order.click();
	}
	
	public String OrderSuccess() {
		return success.getText();
	}
	
}
