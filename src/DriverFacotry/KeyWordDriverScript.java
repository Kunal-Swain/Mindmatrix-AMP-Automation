package DriverFacotry;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import CommonFunctions.FunctionLibrary;
import Constant.PBConstant;
import utilities.ExcelFIleUtil;

public class KeyWordDriverScript extends PBConstant{
	String inputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestInput\\Controller.xlsx";
	String outputpath = "D:\\Automation\\Projects\\Selenium_MrngBatch\\Automation_AMP\\TestOuput\\keywordresult.xlsx";
	String TCsheet = "TestCases";
	String TSsheet = "TestSteps";
	ExtentReports report = new ExtentReports("./ExtentReports/Dkeywordreport.html");;
	ExtentTest test;
	@Test
	public void startTest()throws Throwable
	{
		boolean res = false;
		String tcres = "";
		//access excel file method
		ExcelFIleUtil xl = new ExcelFIleUtil(inputpath);
		//count tcsheet rows
		int TCcount = xl.rowCount(TCsheet);
		//count tssheet rows
		int TScount = xl.rowCount(TSsheet);
		Reporter.log(TCcount+" : "+TScount);
		//iterate all test cases in tcsheet
		for(int i = 1; i<=TCcount; i++) {
			//extent report for test cases
			test = report.startTest("Keyword Test cases");
			//read execute cell
			String execute = xl.getCellData(TCsheet, i, 2);
			if(execute.equalsIgnoreCase("Y")) {
				//read test id
				String tcid = xl.getCellData(TCsheet, i, 0);
				//iterate all rows on tssheet
				for(int j = 1; j <= TScount; j++) 
				{
					//declare description for extent report
					String description = xl.getCellData(TSsheet, j, 2);
					//read tsid cell
					String tsid = xl.getCellData(TSsheet, j, 0);
					if(tcid.equalsIgnoreCase(tsid)) {
						//read keyword cell
						String keyword = xl.getCellData(TSsheet, j, 3);
						if(keyword.equalsIgnoreCase("Admin Login"))
						{
							test.log(LogStatus.INFO, description);
							res = FunctionLibrary.verifyLogin("Admin", "Admin");
						}
						else if(keyword.equalsIgnoreCase("New Branch Creation"))
						{
							test.log(LogStatus.INFO, description);
							//below calls because it is void type so we can call like this
							FunctionLibrary.clickBranches();
							res = FunctionLibrary.createBranch("BranchName", "branch add 1", "Branch add 2", "Branch Add 3", "branch area", "78410", "INDIA", "Delhi", "Delhi");		
						}
						else if(keyword.equalsIgnoreCase("Update Branch")) {
							test.log(LogStatus.INFO, description);
							FunctionLibrary.clickBranches();
							res = FunctionLibrary.branchUpdation("chenged", "Changed add", "54545");
						}
						else if(keyword.equalsIgnoreCase("Admin Logout"))
						{
							test.log(LogStatus.INFO, description);
							res = FunctionLibrary.logoutcheck();
						}
						String tsres = "";
						if(res) {
							test.log(LogStatus.PASS, description);
							tsres = "Pass";
							//write into teststep sheet
							xl.setCellData(TSsheet, j, 4, tsres, outputpath);
						}
						else {
							test.log(LogStatus.FAIL, description);
							tsres = "Fail";
							//write into teststep sheet
							xl.setCellData(TSsheet, j, 4, tsres, outputpath);
						}
						tcres = tsres;
					}
					
				}
				report.endTest(test);
				report.flush();
				// write into tc sheet pass or fail on behalf of tssheet
				xl.setCellData(TCsheet, i, 3, tcres, outputpath);
			}
			else {
				//write result as blocked
				xl.setCellData(TCsheet, i, 3, "Blocked", outputpath);
				
			}
		}
	}
}
