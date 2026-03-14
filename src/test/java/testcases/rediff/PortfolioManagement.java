package testcases.rediff;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import testBase.basetest;

public class PortfolioManagement extends basetest{
	@Test
	public void createPortfolio(ITestContext context) throws InterruptedException {
		System.out.println("Navigating to amazon");
//	//	app.delay();
		
		//test.log(Status.INFO,"Navigating to amazon");
		app.log("Navigating to amazon" );
		app.navigate("https://amazon.com");
		
		app.delay();
		// app.quit();	
	}
	
	@Test
	public void logout() {
//		app.openBrowser("Chrome");	
//		app.navigate("https://amazon.com");
		test.log(Status.INFO,"Closing window");
		app.quit();
	app.log("quitting the driver");
		
		app.log("session is logging out");	
	}
	@Test
	public void formpage() {
		app.log("in form page");
		app.reportFailure("some fields are empty", false);
		app.log("form page loaded successfully");	
	}
	@Test
	public void regipage() {
		app.log("in regi page" );
		app.reportFailure("please fill Mandatory fields", false);
		app.log("registration page");
	}
}
