package stepdefinition;

import org.openqa.selenium.By;

import BaseClassPackage.Base;
import pageexecution.Login;

public class validInvalid extends Login
{
	public static void loginmethod(String username, String password ) 
	{
		chromebrowserLaunch();
		getURL("https://practicetestautomation.com/practice-test-login/");
		Login object =  new Login();
		
		String[][] testdata= {{"invalidusername", "Password"},
				{"invalidusername", "invalidPassword"},
		{"invalidusername", "Password"},
		{"submit", "Password"}};
		
		for(int i=0; i<testdata.length; i++) 
		{
			String username1 = testdata[i][0];
			String password1 = testdata[i][1];
			

		            System.out.println("\nAttempt " + (i + 1) + ": Trying username = " + username + " and password = " + password);
		            // object.loginmethod1(username1, password1);
		            
		            if (driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).isDisplayed()) 
		            {
		                System.out.println("✅ Login successful!");
		            } else 
		            {
		                System.out.println("❌ Login failed!");
		            }
			
		}
	}

}
