package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage {

	public WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="input#userEmail")
	WebElement email;
	
	@FindBy(css="input#userPassword")
	WebElement password;
	
	@FindBy(css="input#login")
	WebElement login;
	
	public void enterEmail(String emailId) {
		email.sendKeys(emailId);
		
	}
	
	public void enterPassword(String Password) {
		password.sendKeys(Password);
	}
	
	public OrdersPage clickLogin() {
		login.click();
		OrdersPage op = new OrdersPage(driver);
		return op;
	}
	
}
