package stepdefinition;

import org.openqa.selenium.By;

import BaseClassPackage.Base;
import pageexecution.Login;

public class Steps extends Login
{
	
	  public static void main(String[]args)
	  { 
		  chromebrowserLaunch();
	  getURL("https://practicetestautomation.com/practice-test-login/");
	  //loginmethod1("username","password"); 
	  
	  Login object =  new Login();
	  
	  String[][] testdata= {{"invalidusername", "Password123"},
				{"invalidusername", "invalidPassword"},
		{"invalidusername", "Password"},
		{"student", "Password123"}};
		
		for(int i=0; i<testdata.length; i++) 
		{
			String username1 = testdata[i][0];
			String password1 = testdata[i][1];
			

		            System.out.println("\nAttempt " + (i + 1) + ": Trying username = " + username1 + " and password = " + password1);
		            object.loginmethod1(username1, password1);
		         
		         
		            if (driver.findElements(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).size()>0) 
		            {
		                System.out.println("✅ Login successful!");
		     
		            } 
		            else 
		            {
		                System.out.println("❌ Login failed!");
		            }
		     }
		        
			
		}
	  
	  
	  
	  
	 
}
