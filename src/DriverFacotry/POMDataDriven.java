package DriverFacotry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ApplicationLayer.AddUserPage;
import ApplicationLayer.LoginPage;
import ApplicationLayer.LogoutPage;
import utilities.ExcelFIleUtil;

public class POMDataDriven {
	WebDriver driver;
	String inputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestInput\\UserData.xlsx";
	String outputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestOuput\\ResultsuserData.xlsx";
	@BeforeTest
	public void adminLogin()throws Throwable{

		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		LoginPage login = PageFactory.initElements(driver, LoginPage.class);
		login.verifyLogin("Admin", "Qedge123!@#");
	}
	@Test
	public void validateUser()throws Throwable {
		ExcelFIleUtil xl = new ExcelFIleUtil(inputpath);
		int rc = xl.rowCount("Sheet1");
		Reporter.log("No of rows are:: "+rc, true);
		for(int i = 1; i <= rc; i++) {
			String role = xl.getCellData("Sheet1", i, 0);
			String ename = xl.getCellData("Sheet1", i, 1);
			String username = xl.getCellData("Sheet1", i, 2);
			String password = xl.getCellData("Sheet1", i, 3);
			String cpassword = xl.getCellData("Sheet1", i, 4);
			AddUserPage user = PageFactory.initElements(driver, AddUserPage.class);
			user.verifyUser(role, ename, username, password, cpassword);
			String expected = "viewSystemUsers";
			String actual = driver.getCurrentUrl();
			if(actual.contains(expected)) {
				Reporter.log("User Created Sucess", true);
				xl.setCellData("Sheet1", i, 5, "User Created Success", outputpath);
				xl.setCellData("Sheet1", i, 6, "Pass", outputpath);
		
			}
			else {
				Reporter.log("User Created Failed", true);
				xl.setCellData("Sheet1", i, 5, "User Created Failed", outputpath);
				xl.setCellData("Sheet1", i, 6, "Fail", outputpath);
			}
		}
	}
	@AfterTest
	public void logoutapp()throws Throwable{
		LogoutPage logout = PageFactory.initElements(driver, LogoutPage.class);
		driver.close();
	}
}
