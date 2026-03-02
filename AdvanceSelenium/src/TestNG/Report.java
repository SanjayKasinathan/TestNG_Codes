package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Report {
	
	
	@Test
	public void report()
	{
		
		System.out.println("Hello");
		WebDriver driver = new ChromeDriver();
		driver.get("https;//www.flipkart.com");
		
		Reporter.log("Hi", false);
		Reporter.log("Bye", false);
		
	}

}
