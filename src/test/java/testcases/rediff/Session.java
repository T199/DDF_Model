package testcases.rediff;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import testBase.basetest;

public class Session extends basetest {
	@Test
	public void doLogin(ITestContext context) {
	app.log("opening in chrome");
	app.openBrowser("Mozilla","N");	
	//app .navigate("https://amazon.com");
	}
//	@Test
//	public void createPortfolio(ITestContext context) {
//		System.out.println("Creating portfolio");
//	//	app.delay();
//		//app.navigate("url");
//		test.log(Status.INFO,"entering in session");
//		app.navigate("https://amazon.com");
////		 
////		//app.quit();
////		
////	}
////	@Test
////	public void logout() {
//////		app.openBrowser("Chrome");	
//////		app.navigate("https://amazon.com");
////		app.quit();
////		
////		System.out.println("session is logging out");
////		
////	}
//	
//	
//
//}
}
