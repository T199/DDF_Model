package Keywords;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;

public class ApplicationKeywords extends ValidationKeywords {
	public ApplicationKeywords() {
		softAssert = new SoftAssert();
	}

	public void setReport(ExtentTest test) {
		this.test=test;
	}
	

}
