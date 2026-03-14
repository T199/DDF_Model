package testcases;

import org.testng.annotations.Test;

import testBase.basetest;

public class testA extends basetest {
	
	@Test(priority=1)
	public void regi_test() {
		System.out.println("in regi_Test A");
	}
	@Test(priority=2)
	public void temp_test() {
		System.out.println("in temp TestA");
	}
}
