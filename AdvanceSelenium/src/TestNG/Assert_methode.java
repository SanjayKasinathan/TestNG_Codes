package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assert_methode 
{
	
	@Test
	public void demo() throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https:/www.facebook.com");
		
		
		String title = driver.getTitle();
		System.out.println(title);
		
		Assert.assertEquals(title, "Facebook – log in or sign up");
		
		Assert.assertNotEquals(title, "Instagram");
		
		boolean dis =driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();
		Assert.assertTrue(dis);
		Assert.assertFalse(dis);
		
		String text = driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).getText();
		System.out.println(text);
		
		Assert.assertNull(text);
		Assert.assertNotNull(text);
		
		Assert.assertEquals(text, "Create new account");
		
		Assert.fail();
		
		driver.findElement(By.partialLinkText("password")).click();
		
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
