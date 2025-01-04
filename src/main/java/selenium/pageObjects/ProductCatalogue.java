package selenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenium.abstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {

	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> items=driver.findElements(By.xpath("//div[@class='card-body']/h5/b"));
	
	@FindBy(xpath="//div[@class='card-body']/h5/b")
	List<WebElement> items;
	
	
	By i=By.xpath("//div[@class='card-body']/h5/b");
	By atc=By.xpath("//button[@class='btn w-10 rounded']");
	By tMessage=By.cssSelector("#toast-container");

	
	public List<WebElement> itemsList()  {
		
		//waitForElement(i);
		return items;
	}
	
	public WebElement selectItem(String productName) {
		WebElement item=itemsList().stream().filter(p->p.getText().equalsIgnoreCase(productName)).findFirst().orElse(null);
		return item;
	}
	
	public void addToCart(String productName) throws InterruptedException {
		WebElement item=selectItem(productName);
		item.findElement(atc).click();
		
		//waitForElement(tMessage);
		Thread.sleep(5000);
		
	}
	
	

}
