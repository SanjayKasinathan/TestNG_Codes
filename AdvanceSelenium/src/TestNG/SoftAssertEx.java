package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertEx 
{
	
	@Test
	public void demo() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https:/www.facebook.com");
		
		
		String title = driver.getTitle();
		System.out.println(title);
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(title, "Facebook – log in or sign up");
		
		
		driver.findElement(By.partialLinkText("password")).click();
		
		sa.assertAll();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
