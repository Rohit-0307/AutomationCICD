package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pageObjects.LoginPage;

public class BasePage {

	public WebDriver driver;
	public LoginPage lp;

	public WebDriver getWebDriver() throws IOException {
		return WebDriverInstance.getWebDriver();
	}

	@BeforeMethod
	public LoginPage goToShoppingPage() throws IOException {
		driver = getWebDriver();
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\config.properties");
		prop.load(fis);
		String Url = prop.getProperty("url");
		driver.navigate().to(Url);
		lp = new LoginPage(driver);
		return lp;
	}

	@AfterMethod
	public void tearDown() throws IOException {
		WebDriverInstance.cleanupDriver();
	}

	public String takeSnapshot(String testcaseName) throws WebDriverException, IOException {
		File srcFile = ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.FILE);
		File tarFile = new File(System.getProperty("user.dir") + "\\target\\screenshots\\" + timestamp() + ".png");
		FileUtils.copyFile(srcFile, tarFile);
		return System.getProperty("user.dir") + "\\target\\screenshots\\" + timestamp() + ".png";
	}

	public String timestamp() {
		//Use the format() method to convert a Date object to a String.
		return new SimpleDateFormat("dd-MM-yyyy HH-mm-ss").format(new Date());
		//Use the parse() method to convert a String to a Date object
	}
}
