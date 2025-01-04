package selenium.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

import selenium.abstractComponents.AbstractComponents;

public class Order extends AbstractComponents {

	
	public WebDriver driver;
	
	public Order(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//tr[@class='ng-star-inserted']/td[2]")
	List<WebElement> orderList;
	
	public List<WebElement> getOrderList() {
		
		return orderList ;
	}
	
	public Boolean checkItem(String productName) {
		Boolean n=getOrderList().stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
		return n;
		
	}
	
	

}
