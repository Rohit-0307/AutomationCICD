package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class ResuableMethods extends BasePage {

	public WebDriver driver;
	public WebDriverWait w;
	
	public ResuableMethods(WebDriver driver) {
		this.driver=driver;
	}
	
	By wait=By.xpath("//div[@id='toast-container']");
	By coupon=By.xpath("//p[contains(text(),'Coupon')]");
	By order=By.cssSelector("a[class*='action__submit']");
	
	public void waitForElementToBeAdded() {
		w=new WebDriverWait(driver,Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(wait));
	}
	
	public void waitForCouponToBeApplied() {
		w=new WebDriverWait(driver,Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(coupon));
	}
	
	public void waitForElementToBePresent() {
		w=new WebDriverWait(driver,Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(order));
	}

}
