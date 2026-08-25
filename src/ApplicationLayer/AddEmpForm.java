package ApplicationLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class AddEmpForm {
	WebDriver driver;
	public AddEmpForm(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "menu_pim_viewPimModule")
	WebElement clickpim;
	//menu_pim_viewEmployeeList
	@FindBy(id = "menu_pim_viewEmployeeList")
	WebElement clickEmpList;
	@FindBy(id = "btnAdd")
	WebElement clickaddbtn;
	@FindBy(id = "firstName")
	WebElement enterfname;
	@FindBy(id = "middleName")
	WebElement entermname;
	@FindBy(id = "lastName")
	WebElement enterlname;
	@FindBy(id = "btnSave")
	WebElement clicksavebtn;
	public void verifyEmp(String fname, String mname,String lname )throws Throwable {
		Actions ac = new Actions(driver);
		ac.moveToElement(this.clickpim).click().perform();
		ac.moveToElement(this.clickEmpList).click().perform();
		ac.moveToElement(this.clickaddbtn).click().perform();
		Thread.sleep(3000);
		this.enterfname.sendKeys(fname);
		this.entermname.sendKeys(mname);
		this.enterlname.sendKeys(lname);
		ac.moveToElement(this.clicksavebtn).click().build().perform();
		Thread.sleep(3000);
	}
}
