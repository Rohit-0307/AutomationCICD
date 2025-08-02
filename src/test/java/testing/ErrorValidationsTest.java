package testing;



import selenium.TestComponents.BaseTest;
import selenium.pageObjects.Cart;
import selenium.pageObjects.ProductCatalogue;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(selenium.TestComponents.Listener.class)
public class ErrorValidationsTest extends BaseTest {
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=selenium.TestComponents.Retry.class)
	public void loginErrorValidations() {
	
	lp.logInApplication("rbxxyx12@gmail.com", "Rohit@123");
	Assert.assertEquals("Incorrect email or password.",lp.getErrorMessage());
		
	}
	
	@Test
	public void productValidations() throws InterruptedException {
       String productName="ADIDAS ORIGINAL";
		
		ProductCatalogue pc=lp.logInApplication("rbxxyy123@gmail.com", "Rohit@1234");
		
		List<WebElement> items=pc.itemsList();
		pc.addToCart(productName);	
		Cart ci=pc.clickCart();
		
		List<WebElement> cartItems=ci.cartItemsList();
		Assert.assertTrue(ci.checkItem(productName));
	}
	

}
