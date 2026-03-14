package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.SkipException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Keywords.ApplicationKeywords;
import reports.ExtentManager;

public class basetest  {
	//public WebDriver driver;
	public ApplicationKeywords app;
	public ExtentReports rep;
	public ExtentTest test;

	@BeforeTest(alwaysRun=true)
	public void beforetest(ITestContext context) {
		System.out.println("--Before test--");
	//	driver= new ChromeDriver();
		rep = ExtentManager.getReports();
		test=rep.createTest(context.getCurrentXmlTest().getName());
		test.log(Status.INFO,"starting test"+context.getCurrentXmlTest().getName());
		app = new ApplicationKeywords();
		
		context.setAttribute("app",app);
		app.setReport(test);
		context.setAttribute("rep", rep);
		context.setAttribute("test", test);
		
	}
	
	@BeforeMethod(alwaysRun=true)
	public void beforemethod(ITestContext context) {
		System.out.println("Before Method");
		 test = (ExtentTest) context.getAttribute("test");
		app = (ApplicationKeywords)context.getAttribute("app");	
		 rep = (ExtentReports) context.getAttribute("rep");
		String criticalFailure=(String) context.getAttribute("criticalFailure");
		if(criticalFailure!=null && criticalFailure.equals("Y")) {
			test.log(Status.SKIP,"CriticalFailure in previous Test");
			throw new SkipException("critical failure in previous test");
		}
	}
//	@AfterSuite(alwaysRun=true)
//	public void teardown() {
//		driver.close();
//		
//	}
	@AfterTest(alwaysRun=true)
	public void quit() {
		if(rep!=null)
			rep.flush();
		
	}

}
