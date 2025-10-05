package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverInstance {
	
	public static ThreadLocal<WebDriver> driver=new ThreadLocal<WebDriver>();
	
	public static WebDriver getWebDriver() throws IOException {
		
		if(driver.get()==null) {
			driver.set(setDriver());
		}
		return driver.get();
	}
	
	public static WebDriver setDriver() throws IOException {
		 WebDriver driver=null;
		 Properties p=new Properties();
		 FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\resources\\config.properties");
		 p.load(fis);
		 
		 String browserName=System.getProperty("browser")!=null?System.getProperty("browser"):p.getProperty("browser");
		 if(browserName.equalsIgnoreCase("chrome")) {
			 /*System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"\\src\\main\\java\\drivers\\chromedriver.exe");*/
			 WebDriverManager.chromedriver().setup();
			 ChromeOptions option=new ChromeOptions();
			 option.addArguments("start-maximized");
			 driver=new ChromeDriver(option);
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		 }
		 return driver;
	}

	public static void cleanupDriver() {
		driver.get().quit();
		driver.remove();
	}
}
