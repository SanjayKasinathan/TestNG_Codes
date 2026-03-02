package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class group {
	
	@Test (groups = "Sanity")
	public void Sql()
	{
		System.out.println("SQL");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		
		driver.quit();
	}
	
	@Test (groups = "regression")
	public void java()
	{
		System.out.println("JAVA");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com");
		driver.quit();
	}
	
	@Test (groups = "Sanity")
	public void manualtesting()
	{
		System.out.println("manual testing");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ajio.com");
		driver.quit();
	}
	
	@Test (groups = "regression")
	public void automation()
	{
		System.out.println("Automation Testing");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.whatsapp.com");
		driver.quit();
	}
}
