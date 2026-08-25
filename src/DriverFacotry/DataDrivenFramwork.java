package DriverFacotry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utilities.ExcelFIleUtil;

public class DataDrivenFramwork {
	WebDriver driver;
	ExtentReports report;
	ExtentTest test;
	String inputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestInput\\Register.xlsx";
	String outputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestOuput\\Regoutput.xlsx";
	@BeforeTest
	public void setUp()
	{
		report = new ExtentReports("./ExtentReports/DataDrivenFramework.html");
		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test
	public void verifyRegister()throws Throwable
	{
		//access excel method
		ExcelFIleUtil xl = new ExcelFIleUtil(inputpath);
		
		//count no of rows
		int rc = xl.rowCount("Sheet1");
		Reporter.log("Number of rows: "+rc, true);
		for(int i = 1;i <= rc;i++ ) {
			test = report.startTest("Registration");
			driver.get("https://demo.opencart.com/index.php?route=account/register&language=en-gb");
			Thread.sleep(2000);
			String fname = xl.getCellData("Sheet1", i, 0);
			String lname = xl.getCellData("Sheet1", i, 1);
			String email = xl.getCellData("Sheet1", i, 2);
			String password = xl.getCellData("Sheet1", i, 3);
			//inspect
			driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(fname);
			driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(lname);
			driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
			driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
			//driver.findElement(By.xpath("//body/main[1]/div[2]/div[1]/div[1]/form[1]/div[1]/div[1]/div[1]/input[1]")).click();
			Thread.sleep(1000);
			//driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
			String expected = "register";
			String actual = driver.getCurrentUrl();
			if(actual.contains(expected)) {
				Reporter.log("Register success", true);
				xl.setCellData("Sheet1", i, 4, "Register success", outputpath);
				xl.setCellData("Sheet1", i, 5, "Pass", outputpath);
				test.log(LogStatus.PASS, "Register Success");
			}
			else {
				Reporter.log("Register Fail", true);
				xl.setCellData("Sheet1", i, 4, "Register Fail", outputpath);
				xl.setCellData("Sheet1", i, 5, "Fail", outputpath);
				test.log(LogStatus.FAIL, "Register failed");
			}
			report.endTest(test);
			report.flush();
		}
	}
	@AfterTest
	public void tearDown() {
		driver.close();
	}	
}
