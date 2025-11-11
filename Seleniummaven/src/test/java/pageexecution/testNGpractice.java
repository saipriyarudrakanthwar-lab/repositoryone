package pageexecution;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testNGpractice 
{
	 @BeforeClass
	    public void setupClass() {
	        System.out.println("Before Class - Run once before all tests");
	    }

	    @AfterClass
	    public void teardownClass() {
	        System.out.println("After Class - Run once after all tests");
	    }

	    @BeforeMethod
	    public void setupMethod() {
	        System.out.println("Before Method - Run before each test");
	    }

	    @AfterMethod
	    public void teardownMethod() {
	        System.out.println("After Method - Run after each test");
	    }

	    @Test
	    public void test1() {
	        System.out.println("Test 1 is running");
	    }

	    @Test
	    public void test2() {
	        System.out.println("Test 2 is running");
	    }

}
