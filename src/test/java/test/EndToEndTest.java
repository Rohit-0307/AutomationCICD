package test;

import java.io.IOException;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BasePage;
import pageObjects.CheckoutPage;
import pageObjects.OrdersPage;
import pageObjects.PaymentPage;
import utils.ResuableMethods;

@Listeners(utils.Listener.class)
public class EndToEndTest extends BasePage {
	private static Logger logger = LogManager.getLogger(EndToEndTest.class);

	@Test(dataProvider = "testData")
	public void shoppingItem(HashMap<String, String> input) throws IOException, InterruptedException {

		lp.enterEmail(input.get("email"));
		lp.enterPassword(input.get("password"));
		OrdersPage op = lp.clickLogin();
		logger.warn("This page takes sometime to load");
		Thread.sleep(5000);
		logger.info("Add the selected Item");
		ResuableMethods rm = op.selectItem(input.get("itemName"));
		rm.waitForElementToBeAdded();
		CheckoutPage cp = op.addToCart();

		Assert.assertEquals(cp.getSubtotal(), cp.getTotal());
		PaymentPage pp = cp.goToCheckout();
		logger.warn("Checkout Page is a bit slow");
		Thread.sleep(3000);

		pp.applyCoupon(input.get("coupon"));
		pp.addCoupon();
		rm.waitForCouponToBeApplied();
		pp.selectCountry(input.get("country"));
		rm.waitForElementToBePresent();
		pp.placeOrder();
		Assert.assertEquals(pp.successfulOrder(), input.get("message"));

	}

	@DataProvider(name = "testData")
	public Object[][] getData() {

		HashMap<String, String> map1 = new HashMap<String, String>();
		map1.put("email", "rbxxxx123@gmail.com");
		map1.put("password", "Rohit@123");
		map1.put("itemName", "ADIDAS ORIGINAL");
		map1.put("coupon", "rahulshettyacademy");
		map1.put("country", "ind");
		map1.put("message", "THANKYOU FOR THE ORDER.");

		HashMap<String, String> map2 = new HashMap<String, String>();
		map2.put("email", "rbxxxx123@gmail.com");
		map2.put("password", "Rohit@123");
		map2.put("itemName", "iphone 13 pro");
		map2.put("coupon", "rahulshettyacademy");
		map2.put("country", "ind");
		map2.put("message", "THANKYOU FOR THE ORDER.");
		return new Object[][] { { map1 } , {map2}};

	}
}
