package Keywords;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.HttpCommandExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import reports.ExtentManager;

public class GenericKeywords {
	public WebDriver driver;
	public Properties prop;
	public ExtentTest test;
	public SoftAssert softAssert;
	
	
	public void openBrowser(String browser,String mach) {
	log("Opening in browser");
	
		if(mach.equals("Y")) {
			DesiredCapabilities cap = new DesiredCapabilities();
			if(browser.equals("Chrome")) {
//				ChromeOptions options = new ChromeOptions();
//		        options.setCapability("platformName", "Windows"); // optional
				cap.setBrowserName("Chrome");
				//cap.setPlatform(org.openqa.selenium.Platform.WINDOWS);
				cap.setVersion("latest");
			
			}
			else if(browser.equals("Mozilla")) {
//				FirefoxOptions options = new FirefoxOptions();
//				options.setCapability("platformName","Windows");
				cap.setBrowserName("Mozilla");
				cap.setPlatform(org.openqa.selenium.Platform.WINDOWS);
			}
			try {
//				URL hubUrl = new URL("http://localhost:4444/wd/hub");
//
//				// Configure timeouts (connect, read, etc.)
//				HttpCommandExecutor executor = new HttpCommandExecutor(hubUrl);
//				(  executor).setCommandTimeout(Duration.ofSeconds(120)); // increase timeout
				
				URL hubUrl = new URL("http://localhost:4444/wd/hub");
				
				driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
				Thread.sleep(10000);
			}catch(Exception e) {
				e.printStackTrace();
			}
			//driver= new ChromeDriver();
		}
		
		else if(mach.equals("N")) {
			if(browser.equals("Chrome")) {
				driver= new ChromeDriver();
			
		}
			else if(browser.equals("Mozilla")) {
				driver = new FirefoxDriver();
			}
		}
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
	}
	public void navigate(String url) {
		log("opening url");
		driver.get(url);
	}
	public void quit() {
		log("closing the driver");
		driver.close();
	}
	public void delay() throws InterruptedException {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Thread.sleep(5000);
		takeScreenShot();
		Thread.sleep(4000);
	}
	public void log(String msg) {
		test.log(Status.INFO, msg);
	}
	public void reportFailure(String failureMsg,boolean stopOnFailure) {
		log(failureMsg);
		test.log(Status.FAIL,failureMsg);
		softAssert.fail(failureMsg);
		if(stopOnFailure)
			Reporter.getCurrentTestResult().getTestContext().setAttribute("criticalFailure","Y");
			assertAll();
	}
	public void assertAll() {
		
		softAssert.assertAll();
	}
	public void takeScreenShot(){
		// fileName of the screenshot
		Date d=new Date();
		String screenshotFile=d.toString().replace(":", "_").replace(" ", "_")+".png";
		// take screenshot
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			// get the dynamic folder name
			FileUtils.copyFile(srcFile, new File(ExtentManager.screenshotFolderPath+"//"+screenshotFile));
			//put screenshot file in reports
			test.log(Status.INFO,"Screenshot-> "+ test.addScreenCaptureFromPath(ExtentManager.screenshotFolderPath+"//"+screenshotFile));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	

}
