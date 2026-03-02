package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(ListenerClassEx.class)
public class Whatsapp extends Confiz {
	
	@Test
	
	public void whatsapp()
	{
		
		driver.findElement(By.xpath("(//span[text()='Ap'])[2]")).click();
	}

	

}
