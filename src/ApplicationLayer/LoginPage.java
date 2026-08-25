package ApplicationLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;
	//below we declare a cunstructor
	public LoginPage(WebDriver driver) {
		this.driver = driver; //here we override webdriver method
	}
	//maintain repository for login
	@FindBy(xpath = "//input[@name='txtUsername']")
	WebElement enterusername;
	@FindBy(xpath = "//input[@id='txtPassword']")
	WebElement enterpassword;
	@FindBy(xpath = "//input[@id='btnLogin']")
	WebElement clickloginbtn;
	//write method
	public void verifyLogin(String username, String password)throws Throwable {
		this.enterusername.sendKeys(username);
		this.enterpassword.sendKeys(password);
		this.clickloginbtn.click();
		Thread.sleep(2000);
	}
}
