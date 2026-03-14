package testcases.rediff;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import testBase.basetest;

public class Homepage extends basetest {
	@Test
	public void homepage() {
	app.log("u r in second test");
	app.log("u r in homepage");	
		//app.log("u r in second test");
	}
	@Test
	public void addCart() {
		test.log(Status.SKIP, "i am skipping this hometest");
	}

}
