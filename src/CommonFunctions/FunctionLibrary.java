package CommonFunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

import Constant.PBConstant;

public class FunctionLibrary extends PBConstant{
	// method for login
	public static boolean verifyLogin(String username, String password)throws Throwable {
		driver.findElement(By.xpath(config.getProperty("ObjUsername"))).sendKeys(username);
		driver.findElement(By.xpath(config.getProperty("ObjPassword"))).sendKeys(password);
		driver.findElement(By.xpath(config.getProperty("ObjLoginbtn"))).click();
		Thread.sleep(2000);
		String expected = "adminflow";
		String actual = driver.getCurrentUrl();
		if(actual.toLowerCase().contains(expected.toLowerCase())){
			Reporter.log("Login Success: "+expected+" "+actual, true);
			return true;
		}
		else{
			Reporter.log("Login Fail: "+expected+" "+actual, true);
			return false;
		}
	}
	// method for branch click
	public static void clickBranches()throws Throwable {
		driver.findElement(By.xpath(config.getProperty("ObjBranches"))).click();
		Thread.sleep(2000);
	}
	//method for create branch
	public static boolean createBranch(String brname,String add1, String add2, String add3, String area, String zipcode, String country, String state, String city )throws Throwable{
		driver.findElement(By.xpath(config.getProperty("ObjNewBranch"))).click();
		driver.findElement(By.xpath(config.getProperty("ObjBName"))).sendKeys(brname);
		driver.findElement(By.xpath(config.getProperty("ObjAddress1"))).sendKeys(add1);
		driver.findElement(By.xpath(config.getProperty("ObjAddress2"))).sendKeys(add2);
		driver.findElement(By.xpath(config.getProperty("ObjAddress3"))).sendKeys(add3);
		driver.findElement(By.xpath(config.getProperty("ObjArea"))).sendKeys(area);
		driver.findElement(By.xpath(config.getProperty("ObjZipCode"))).sendKeys(zipcode);
		new Select(driver.findElement(By.xpath(config.getProperty("ObjCountry")))).selectByVisibleText(country);
		Thread.sleep(1000);
		new Select(driver.findElement(By.xpath(config.getProperty("ObjState")))).selectByVisibleText(state);
		Thread.sleep(1000);
		new Select(driver.findElement(By.xpath(config.getProperty("ObjCity")))).selectByVisibleText(city);
		Thread.sleep(1000);
		driver.findElement(By.xpath(config.getProperty("ObjSubmit"))).click();
		Thread.sleep(2000);
		//capture alert method
		String newbranchalert = driver.switchTo().alert().getText();
		String expected = "New Branch with";
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		if(newbranchalert.toLowerCase().contains(expected.toLowerCase())) {
			Reporter.log("Branch created successful: "+newbranchalert+" "+expected, true);
			return true;
		}
		else {
			Reporter.log("Branch created failed: "+newbranchalert+" "+expected, true);
			return false;
		}
	}
	//method for branch updation
	public static boolean branchUpdation(String branchnm, String address1, String zip)throws Throwable{
		driver.findElement(By.xpath(config.getProperty("ObjEdit"))).click();
		Thread.sleep(2000);
		WebElement branchname = driver.findElement(By.xpath(config.getProperty("ObjBranchName")));
		branchname.clear();
		branchname.sendKeys(branchnm);
		Thread.sleep(1000);
		WebElement addres1 = driver.findElement(By.xpath(config.getProperty("ObjAddress")));
		addres1.clear();
		addres1.sendKeys(address1);
		Thread.sleep(1000);
		WebElement zipp = driver.findElement(By.xpath(config.getProperty("ObjZip")));
		zipp.clear();
		zipp.sendKeys(zip);
		Thread.sleep(1000);
		driver.findElement(By.xpath(config.getProperty("ObjUpdate"))).click();
		Thread.sleep(2000);
		//alert message
		String updatealert = driver.switchTo().alert().getText();
		String expectedalert = "Branch updated";
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		if(updatealert.toLowerCase().contains(expectedalert.toLowerCase())) {
			Reporter.log("Branch created successful: "+updatealert+" "+expectedalert, true);
			return true;
		}
		else {
			Reporter.log("Branch created failed: "+updatealert+" "+expectedalert, true);
			return false;
		}
	}
	public static boolean logoutcheck()throws Throwable{
		driver.findElement(By.xpath(config.getProperty("ObjLogut"))).click();
		Thread.sleep(1000);
		if(driver.findElement(By.xpath(config.getProperty("ObjLoginbtn"))).isDisplayed()) {
			Reporter.log("Logout Success:", true);
			return true;
		}
		else {
			Reporter.log("Logout Fail:", true);
			return false;
		}
	}
}
