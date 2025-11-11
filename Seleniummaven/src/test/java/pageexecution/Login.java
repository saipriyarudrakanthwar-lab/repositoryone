package pageexecution;

import org.openqa.selenium.By;

import BaseClassPackage.Base;
import pagefactory.Element;
public class Login extends Element

{
	public static void loginmethod1(String username, String password ) 
	{
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("submit")).click();
		
	}

}
