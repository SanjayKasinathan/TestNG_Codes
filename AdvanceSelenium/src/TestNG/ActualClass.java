package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class ActualClass extends Confiz {
	
	
	@Test
	public void addAddress() throws InterruptedException 
	{
		System.out.println("Address");
		
		driver.findElement(By.xpath("(//span[text()='Features'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h5[text()='Status']")).click();
	}

}
