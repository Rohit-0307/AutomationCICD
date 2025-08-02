package selenium.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import selenium.pageObjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public LandingPage lp;

	public WebDriver initializeDriver() throws IOException {

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\selenium\\resources\\global.properties");
		Properties p = new Properties();
		p.load(fis);

		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: p.getProperty("browser");

		if (browserName.contains("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions option = new ChromeOptions();
			if (browserName.contains("headless")) {
				option.addArguments("--headless=new");
			}
			driver = new ChromeDriver(option);
			//full screen
			driver.manage().window().setSize(new Dimension(1440,900));
		} else if (browserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver",
					"C:\\Selenium\\SeleniumFrameworkDesign\\src\\main\\java\\drivers\\geckodriver.exe");
			driver = new EdgeDriver();

		} else {
			System.setProperty("webdriver.gecko.driver",
					"C:\\Selenium\\SeleniumFrameworkDesign\\src\\main\\java\\drivers\\msedgedriver.exe");
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		return driver;

	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApp() throws IOException {

		driver = initializeDriver();
		lp = new LandingPage(driver);
		lp.goTo();
		return lp;

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();
	}

	public String getScreenshotAs(String testCaseName) throws IOException {

		File srcFile = ((TakesScreenshot) initializeDriver()).getScreenshotAs(OutputType.FILE);
		File destFile = new File(System.getProperty("user.dir") + "//reports" + testCaseName + ".png");
		FileUtils.copyFile(srcFile, destFile);
		return System.getProperty("user.dir") + "//reports" + testCaseName + ".png";
	}

}
