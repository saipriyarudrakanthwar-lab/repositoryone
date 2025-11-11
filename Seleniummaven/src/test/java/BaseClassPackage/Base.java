package BaseClassPackage;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base 
{
	public static WebDriver driver;
	
	public static ExtentReports extent;
    public static ExtentTest test;
	
	public static void chromebrowserLaunch() 
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	
	public void setUpReport() 
	{
        // Setup Extent Report
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
	}
	public static void getURL(String url) 
	{
		driver.get(url);
	}
	
	public static void logoutmethod(String url) 
	{
		driver.findElement(By.id("submit")).click();
	}
	
	
    
}
