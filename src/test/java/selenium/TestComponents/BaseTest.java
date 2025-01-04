package selenium.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import selenium.pageObjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
    public LandingPage lp;
	public WebDriver initializeDriver() throws IOException {
		
		
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\selenium\\resources\\global.properties");
		Properties p=new Properties();
		p.load(fis);
		
		
		if(p.getProperty("browser").equalsIgnoreCase("chrome")){
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			
		}
		return driver;
		
		
			
		}
	
	  @BeforeMethod(alwaysRun=true)
	  public LandingPage launchApp() throws IOException {
		  
		  driver=initializeDriver();
		  lp=new LandingPage(driver);
		  lp.goTo();
		  return lp;
	      
	}
	  @AfterMethod(alwaysRun=true)
	  public void tearDown() {
		  driver.close();
	  }
	  
	  public String getScreenshotAs(String testCaseName, WebDriver driver) throws IOException {
			
		   	File srcFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		   	File destFile=new File(System.getProperty("user.dir")+"//reports"+testCaseName+".png");
		   	FileUtils.copyFile(srcFile, destFile);
		   	return System.getProperty("user.dir")+"//reports"+testCaseName+".png";
		}

}
