package ApplicationLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AddUserPage {
	WebDriver driver;
	public AddUserPage(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "menu_admin_viewAdminModule")
	WebElement clickAdmin;
	@FindBy(id = "menu_admin_UserManagement")
	WebElement clickUsermgnt;
	@FindBy(id = "menu_admin_viewSystemUsers")
	WebElement clickUsers;
	@FindBy(xpath = "//input[@id='btnAdd']")
	WebElement clickAddbtn;
	@FindBy(xpath = "//select[@id='systemUser_userType']")
	WebElement selectUser;
	@FindBy(name = "systemUser[employeeName][empName]")
	WebElement EnterEname;
	@FindBy(name = "systemUser[userName]")
	WebElement EnterUsername;
	@FindBy(name = "systemUser[password]")
	WebElement EnterPassword;
	@FindBy(name = "systemUser[confirmPassword]")
	WebElement ConfirmPassword;
	@FindBy(name = "btnSave")
	WebElement clcikSavebtn;
	public void verifyUser(String role, String ename, String username, String password, String cpassword)throws Throwable {
		Actions ac = new Actions(driver);
		ac.moveToElement(this.clickAdmin).perform();
		Thread.sleep(2000);
		ac.moveToElement(this.clickUsermgnt).perform();
		Thread.sleep(2000);
		ac.moveToElement(this.clickUsers).click().perform();
		Thread.sleep(2000);
		ac.moveToElement(this.clickAddbtn).click().perform();
		Thread.sleep(2000);
		new Select(this.selectUser).selectByVisibleText(role);
		Thread.sleep(2000);
		this.EnterEname.sendKeys(ename);
		this.EnterUsername.sendKeys(username);
		this.EnterPassword.sendKeys(password);
		Thread.sleep(2000);
		this.ConfirmPassword.sendKeys(cpassword);
		Thread.sleep(2000);
		Thread.sleep(2000);
		ac.moveToElement(this.clcikSavebtn).click().perform(); //whenever we use action we should need to add perform function
		Thread.sleep(4000);
	}
}
