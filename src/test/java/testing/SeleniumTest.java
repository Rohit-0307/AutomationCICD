package testing;


import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import selenium.TestComponents.BaseTest;
import selenium.pageObjects.Cart;
import selenium.pageObjects.Checkout;
import selenium.pageObjects.LandingPage;
import selenium.pageObjects.Order;
import selenium.pageObjects.ProductCatalogue;

public class SeleniumTest extends BaseTest{
	//String productName="ADIDAS ORIGINAL";
	
	
	@Test(dataProvider="getData",groups= {"Regression"})
	public void ShoppingCart(HashMap<String,String> input) throws InterruptedException, IOException {
		
		ProductCatalogue pc=lp.logInApplication(input.get("email"),input.get("password"));
		
		List<WebElement> items=pc.itemsList();
		pc.addToCart(input.get("productName"));	
		Cart ci=pc.clickCart();
		
		List<WebElement> cartItems=ci.cartItemsList();
		Assert.assertTrue(ci.checkItem(input.get("productName")));
		Checkout ch=ci.proceedToCheckout();
				
		ch.enterCountry("ind");
		List<WebElement> country=ch.getCountry();
		ch.selectCountry();
		ch.placeOrder();
		
		
		String successfulOrder=ch.OrderSuccess();
		
		System.out.println(successfulOrder);
			
	}
	
	@Test(dependsOnMethods= {"ShoppingCart"})
	public void orderHistory() {
		ProductCatalogue pc=lp.logInApplication("rbxxyx123@gmail.com", "Rohit@123");
		Order o=pc.clickOrder();
		//Assert.assertTrue(o.checkItem(productName));
		
		
		
	}
	
	
	
	@DataProvider
	public Object[] getData() {
		//in two dimensional array
		
		HashMap<String,String> map= new HashMap<String,String>();
		map.put("email", "rbxxyx123@gmail.com");
		map.put("password", "Rohit@123");
		map.put("productName", "ADIDAS ORIGINAL");
		
		return new Object[] {map};
		
		//return new Object[][]   {{"rbxxyx123@gmail.com","Rohit@123","Banarsi Saree"},{"rbxxyy123@gmail.com","Rohit@1234","ADIDAS ORIGINAL"}};
	}

}
