package listener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class MyTestNGListener implements ITestListener {
	public void onTestFailure(ITestResult result) {
		System.out.println("----------------test Failed----------------");
		ExtentTest test=(ExtentTest) result.getTestContext().getAttribute("test");
		test.log(Status.FAIL,result.getThrowable().getMessage());
		System.out.println("after testFailure in console------"+ result.getName());
	}
	public void onTestSuccess(ITestResult result) {
		System.out.println("----------------test passed----------------");
		ExtentTest test=(ExtentTest) result.getTestContext().getAttribute("test");
		test.log(Status.PASS,result.getName()+"---Test passed");
		System.out.println("after testsuccess in console------"+ result.getName());
	}
	public void onTestSkip(ITestResult result) {
		System.out.println("----------------test skipped----------------");
		ExtentTest test=(ExtentTest) result.getTestContext().getAttribute("test");
		test.log(Status.SKIP,result.getName()+"---Test SKIPPED");
		System.out.println("after testSkip in console------"+ result.getName());
	}
}
