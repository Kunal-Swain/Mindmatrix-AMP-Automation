package DriverFacotry;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utilities.ExcelFIleUtil;

public class bridgingTech {
	WebDriver driver;
	ExtentReports report;
	ExtentTest test;
	String inputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestInput\\BridgingInput.xlsx";
	String outputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestOuput\\BridigingOutput.xlsx";
	@BeforeTest
	public void setUp()
	{
		report = new ExtentReports("./ExtentReports/bridgingtest.html");
		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test(priority = 0, description = "User Signup (Become a Partner)", enabled=false)
	public void verifyRegister()throws Throwable
	{
		//access excel method
		ExcelFIleUtil xl = new ExcelFIleUtil(inputpath);
		
		//count no of rows
		int rc = xl.rowCount("Sheet1");
		Reporter.log("Number of rows on sheet for registration: "+rc, true);
		for(int i = 1;i <= rc;i++ ) {
			test = report.startTest("Signup user with valid data");
			driver.get("https://dev.practina.com/");
			Thread.sleep(4000);
			 
			
			//inspect
			driver.findElement(By.xpath("//a[contains(text(),'Affiliate')]")).click();
			Reporter.log("Clicked on effiliate: ", true);
			test.log(LogStatus.INFO, "Clicked on effiliate: ");
			Thread.sleep(3000);
			Alert alt = driver.switchTo().alert();
			  alt.accept();
			Thread.sleep(4000);
			driver.findElement(By.xpath("//body/div[@id='mainbody']/div[1]/section[1]/div[1]/div[1]/div[1]/a[1]")).click();
			Reporter.log("Clicked on Become a Partner", true);
			test.log(LogStatus.INFO, "Clicked on Become a Partner");
			Thread.sleep(3000);
			Alert alt2 = driver.switchTo().alert();
			  alt2.accept();
			Thread.sleep(4000);
			driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
			Reporter.log("Clicked on Sign Up", true);
			test.log(LogStatus.INFO, "Clicked on Sign Up");
			String name = xl.getCellData("Sheet1", i, 0);
			String email = xl.getCellData("Sheet1", i, 1);
			String phone = xl.getCellData("Sheet1", i, 2);
			String password = xl.getCellData("Sheet1", i, 3);
			String field = xl.getCellData("Sheet1", i, 5);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-signup[1]/div[1]/app-partner-signup[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/input[1]")).sendKeys(name);
			Reporter.log("Added a valid name on field", true);
			test.log(LogStatus.INFO, "Added a valid name on field");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-signup[1]/div[1]/app-partner-signup[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/input[1]")).sendKeys(email);
			Reporter.log("Added a valid Email on field", true);
			test.log(LogStatus.INFO, "Added a valid Email on field");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-signup[1]/div[1]/app-partner-signup[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[3]/div[1]")).click();
			Reporter.log("Selected Canadian Phone Number", true);
			test.log(LogStatus.INFO, "Selected Canadian Phone Number");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[contains(text(),'Canada')]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-signup[1]/div[1]/app-partner-signup[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[3]/input[1]")).sendKeys(phone);
			Reporter.log("Added a valid Phone Number on field", true);
			test.log(LogStatus.INFO, "Added a valid Phone Number on field");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-signup[1]/div[1]/app-partner-signup[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[4]/input[1]")).sendKeys(password);
			Reporter.log("Added a valid Password on field", true);
			test.log(LogStatus.INFO, "Added a valid Password on field");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//mat-select[@id='mat-select-0']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//body/div[5]/div[2]/div[1]/div[1]/div[1]/mat-option[4]/span[1]")).click();
			Reporter.log("Selected Other on Dropdown", true);
			test.log(LogStatus.INFO, "Selected Other on Dropdown");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@placeholder='Please enter here']")).sendKeys(field);
			Reporter.log("Added a text for other on field", true);
			test.log(LogStatus.INFO, "Added a text for other on field");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
			Reporter.log("Clicked on continue", true);
			test.log(LogStatus.INFO, "Clicked on continue");
			Thread.sleep(8000);
			
			String expected = "business-owner";
			String actual = driver.getCurrentUrl();
			if(actual.contains(expected)) {
				Reporter.log("Register success with valid data", true);
				xl.setCellData("Sheet1", i, 6, "Register success", outputpath);
				xl.setCellData("Sheet1", i, 7, "Pass", outputpath);
				test.log(LogStatus.PASS, "Register Success with valid data");
				//logout
				WebElement ele = driver.findElement(By.xpath("//app-header/div[1]/div[1]/div[5]/app-profile-icon[1]/div[1]/a[1]/img[1]"));
				Actions act = new Actions(driver);
				act.moveToElement(ele).perform();
				Reporter.log("Hover On User Icon", true);
				test.log(LogStatus.INFO, "Hover On User Icon");
				Thread.sleep(1000);
				driver.findElement(By.xpath("//span[contains(text(),'Logout')]")).click();
				Reporter.log("Clicked on Logout", true);
				test.log(LogStatus.INFO, "Clicked on Logout");
				Thread.sleep(1000);
				driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
				Reporter.log("Confirm the popup", true);
				test.log(LogStatus.INFO, "Confirm the popup");
				Thread.sleep(5000);
				String logex = "partner/login";
				String logac = driver.getCurrentUrl();
				if(logac.contains(logex)) {
					Reporter.log("Logout Successfully", true);
					test.log(LogStatus.PASS, "Logout successfully");
				}
				else {
					Reporter.log("Unable To Logout", true);
					test.log(LogStatus.FAIL, "Unable To Logout");
				}			
				
			}
			else {
				Reporter.log("Register Fail", true);
				xl.setCellData("Sheet1", i, 6, "Register Fail", outputpath);
				xl.setCellData("Sheet1", i, 7, "Fail", outputpath);
				test.log(LogStatus.FAIL, "Register failed");
			}
			report.endTest(test);
			report.flush();
		}
	}
	
	@Test(priority = 1, description = "Login With three test cases", enabled=false)
	public void verifyLogin()throws Throwable{
		
		ExcelFIleUtil xl1 = new ExcelFIleUtil(inputpath);
		
		//count no of rows
		int rc1 = xl1.rowCount("Sheet2");
		Reporter.log("Number of rows on sheet for Login: "+rc1, true);
		for(int i = 1;i <= rc1;i++ ) {
			test = report.startTest("Login With 3 test cases");
			driver.get("https://dev.practina.com/partner/login");
			Thread.sleep(4000);
			//inspect
			String logmail = xl1.getCellData("Sheet2", i, 0);
			String logpass = xl1.getCellData("Sheet2", i, 1);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-login[1]/div[1]/div[1]/app-associate-login[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[1]/input[1]")).sendKeys(logmail);
			Reporter.log("Added a Login ID: "+logmail, true);
			test.log(LogStatus.INFO, "Added a Login ID: "+logmail);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-login[1]/div[1]/div[1]/app-associate-login[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/input[1]")).sendKeys(logpass);
			Reporter.log("Added a Login Password: "+logpass, true);
			test.log(LogStatus.INFO, "Added a Login ID: "+logpass);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[contains(text(),'Login Now')]")).click();
			Thread.sleep(9000);
			String expected = "business-owner";
			String actual = driver.getCurrentUrl();
			if(actual.contains(expected)) {
				Reporter.log("Login success with valid data", true);
				xl1.setCellData("Sheet2", i, 2, "Login success", outputpath);
				xl1.setCellData("Sheet2", i, 3, "Pass", outputpath);
				test.log(LogStatus.PASS, "Login Success with valid data");
				//logout
				Thread.sleep(4000);
					//logout
					WebElement ele = driver.findElement(By.xpath("//app-header/div[1]/div[1]/div[5]/app-profile-icon[1]/div[1]/a[1]/img[1]"));
					Actions act = new Actions(driver);
					act.moveToElement(ele).perform();
					Reporter.log("Hover On User Icon", true);
					test.log(LogStatus.INFO, "Hover On User Icon");
					Thread.sleep(1000);
					driver.findElement(By.xpath("//span[contains(text(),'Logout')]")).click();
					Reporter.log("Clicked on Logout", true);
					test.log(LogStatus.INFO, "Clicked on Logout");
					Thread.sleep(1000);
					driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
					Reporter.log("Confirm the popup", true);
					test.log(LogStatus.INFO, "Confirm the popup");
					Thread.sleep(5000);
					String logex = "partner/login";
					String logac = driver.getCurrentUrl();
					if(logac.contains(logex)) {
						Reporter.log("Logout Successfully", true);
						test.log(LogStatus.PASS, "Logout successfully");
					}
					else {
						Reporter.log("Unable To Logout", true);
						test.log(LogStatus.FAIL, "Unable To Logout");
					}			
				
			}
			else {
				Reporter.log("Login Fail", true);
				xl1.setCellData("Sheet2", i, 2, "Login Fail", outputpath);
				xl1.setCellData("Sheet2", i, 3, "Fail", outputpath);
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
