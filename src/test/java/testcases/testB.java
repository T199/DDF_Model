package testcases;

import org.testng.annotations.Test;

import testBase.basetest;

public class testB extends basetest {
	@Test(priority=1)
	public void testb() {
		System.out.println("in TestB");
	}
	@Test(priority=2)
	public void testbb() {
		System.out.println("in TestBB");
	}

}
