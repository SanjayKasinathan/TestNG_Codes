package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Retry_Actual extends Confiz {
	
	
	@Test(retryAnalyzer = RetryEx.class)
	public void retry() throws InterruptedException {
		
		System.out.println("Actual CLS");
		
		driver.findElement(By.xpath("(//span[text()='Blo])[2]")).click();
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
	}

}
