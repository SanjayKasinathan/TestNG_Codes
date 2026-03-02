package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert 
{
	
	@Test
	public void demo() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https:/www.facebook.com");
		
		
		String title = driver.getTitle();
		System.out.println(title);
		
		Assert.assertEquals(title, "Facebook – log in or sign up");
		
		driver.findElement(By.partialLinkText("password")).click();
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
