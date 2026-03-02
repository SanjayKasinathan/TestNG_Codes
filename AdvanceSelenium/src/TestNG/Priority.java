package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Priority {
	
	@Test
	public void Sql()
	{
		System.out.println("Hi SQL");
		WebDriver driver = new ChromeDriver();
		driver.get("Https://www.facebook.com");
	}
	
	@Test
	public void java()
	{
		System.out.println("Hi java");
		WebDriver driver = new ChromeDriver();
		driver.get("Https://www.flipkart.com");
	}
	@Test
	public void Testing()
	{
		System.out.println("Hi Testing");
		WebDriver driver = new ChromeDriver();
		driver.get("Https://www.amazon.com");
	}

}
