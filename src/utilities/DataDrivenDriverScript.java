package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class DataDrivenDriverScript {
	WebDriver driver;
	Properties config;
	FileInputStream fi;
	FileOutputStream fo;
	Workbook wb;
	Sheet ws;
	ExtentReports report;
	ExtentTest test;
	String inputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestInput\\LoginData.xlsx";
	String outputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestOuput\\DataResults.xlsx";
	@BeforeTest
	public void setUp()
	{
		report = new ExtentReports("./ExtentReports/DataDriven.html");
		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test
	public void verifyLogin()throws Throwable
	{
		//create object for property file
		config = new Properties();
		//load file
		config.load(new FileInputStream("D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\PropertyFiles\\Enviroment.properties"));
		fi = new FileInputStream(inputpath);
		wb = WorkbookFactory.create(fi);
		ws = wb.getSheet("Sheet1");
		//count no of rows
		int rc = ws.getLastRowNum();
		Reporter.log("Numbers of Rows are: "+rc,true);
		String username;
		String password;
		for(int i=1; i<=rc; i++)
		{
			//log your reports to extent report
			test = report.startTest("Validate Login Test");
			driver.get(config.getProperty("AppUrl"));
			Thread.sleep(2000);
			//Read username
			username = ws.getRow(i).getCell(0).getStringCellValue();
			//Read Password
			password = ws.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.cssSelector(config.getProperty("ObjUsername"))).sendKeys(username);
			driver.findElement(By.cssSelector(config.getProperty("ObjPassword"))).sendKeys(password);
			driver.findElement(By.cssSelector(config.getProperty("ObjLoginbtn"))).click();
			Thread.sleep(2000);
			String expected = "dashboard";
			String actual = driver.getCurrentUrl();
			if(actual.contains(expected))
			{
				Reporter.log("Login Success",true);
				//Write Into Result Cell
				ws.getRow(i).createCell(2).setCellValue("Login Success");
				//Write Into Status
				ws.getRow(i).createCell(3).setCellValue("Pass");
				// Write into Extent Report
				test.log(LogStatus.PASS, "Login Success");
			}
			else
			{
				//Capture ScreenShot
				File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(screen, new File("./screens/Iteration"+i+" "+"LoginPagefresh.png"));
				//Capture Error message
				String message = driver.findElement(By.cssSelector(config.getProperty("Objerrormsg"))).getText();
				Reporter.log("Login Fail",true);
				ws.getRow(i).createCell(2).setCellValue(message);
				//Write Into Status
				ws.getRow(i).createCell(3).setCellValue("Fail");
				// Write into Extent Report
				test.log(LogStatus.FAIL, message);
				
				
			}
			report.endTest(test);
			report.flush();
		}
		fi.close();
		fo = new FileOutputStream(outputpath);
		wb.write(fo);
		fo.close();
		wb.close();
	}
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}
}
