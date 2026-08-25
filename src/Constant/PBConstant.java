package Constant;

import java.io.FileInputStream;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class PBConstant {
	public static WebDriver driver;
	public static Properties config;
	@BeforeMethod
	public void setUp()throws Throwable
	{
		config = new Properties();
		config.load(new FileInputStream("D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\PropertyFiles\\Primus.properties"));
		if(config.getProperty("Browser").equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(config.getProperty("AppUrl"));
			Thread.sleep(2000);
		}
		else if(config.getProperty("Browser").equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.chrome.driver", "");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(config.getProperty("AppUrl"));
			Thread.sleep(2000);
		}
		else {
			Reporter.log("Browser Value Not Matching", true);
		}
	}
	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
}
