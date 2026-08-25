package ApplicationLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPage {
	@FindBy(xpath = "//a[@id='welcome']")
	WebElement clickwelcome;
	@FindBy(xpath = "//a[contains(text(),'Logout')]")
	WebElement clicklogout;
	public void verifyLogout()throws Throwable
	{
		clickwelcome.click();
		Thread.sleep(2000);
		clicklogout.click();
		Thread.sleep(3000);
	}
}
