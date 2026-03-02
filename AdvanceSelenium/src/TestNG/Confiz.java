package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Confiz 
{
	WebDriver driver;
	
	static WebDriver sDriver;
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Database conncted");
		
	}
	
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Report Started");
		
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Launch Browser");
		
		String browser = "chrome";
		
		if (browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
			
		} else if (browser.equalsIgnoreCase("edge")){
			
			driver = new EdgeDriver();

		}else if (browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		}else {
			System.out.println("Enter the vaild browser");
		}
		
		sDriver = driver;
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.whatsapp.com/");
		
		
	}
	@BeforeMethod
	public void beforeMethode()
	{
		System.out.println("Login");
	}
	@AfterMethod
	public void afterMethode()
	{
		System.out.println("Logout");
	}
	
	@AfterClass
	public void afterClass() throws InterruptedException
	{
		System.out.println("Close Browser");
		
		Thread.sleep(2000);
		driver.quit();
	}
	
	@AfterTest
	public void afterTest()
	{
		System.out.println("Reports Ended");
	}
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("Database Dissconnected");
	}

}
