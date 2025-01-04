package selenium.pageObjects;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenium.abstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(css="#login")
	WebElement submit;
	
	@FindBy(xpath="//div[1]/div[1]/div[1]/div[1]")
	WebElement errorMessage;
	
	public ProductCatalogue logInApplication(String ename,String pass) {
		email.sendKeys(ename);
		password.sendKeys(pass);
		submit.click();
		ProductCatalogue pc=new ProductCatalogue(driver);
		return pc;
		
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	
	}
	
	public String getErrorMessage() {
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}

}
