package DriverFacotry;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ApplicationLayer.AddEmpForm;
import ApplicationLayer.AddUserPage;
import ApplicationLayer.LoginPage;
import ApplicationLayer.LogoutPage;

public class TestScript {
	WebDriver driver;
	@BeforeMethod
	public void adminLogin() throws Throwable
	{
		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		LoginPage login = PageFactory.initElements(driver, LoginPage.class);
		login.verifyLogin("Admin", "Qedge123!@#");
	}
	@Test(priority = 0)
	public void userCreation()throws Throwable {
		AddUserPage user = PageFactory.initElements(driver, AddUserPage.class);
		user.verifyUser("Admin", "basawa kumar", "Adam0909", "Adam0909@", "Adam0909@");
	}
	@Test(priority = 1)
	public void empCreation()throws Throwable{
		AddEmpForm emp = PageFactory.initElements(driver, AddEmpForm.class);
		emp.verifyEmp("Selenium2", "Tester2", "Learning2");
	}
	@AfterMethod
	public void logoutApp()throws Throwable {
		LogoutPage logouts = PageFactory.initElements(driver, LogoutPage.class);
		logouts.verifyLogout();
		driver.close();
	}
}
