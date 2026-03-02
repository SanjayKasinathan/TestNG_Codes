package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderEx {
	
	
	@DataProvider(name = "LoginData")
	public  Object[][] testData() {
		
		Object[][] obj = new Object[3][2];
		
		obj[0][0]="sanjay.kasinathan@wizlogtech.com";
		obj[0][1]="Zxcvbnm@21";
		
		obj[1][0]="singaporeadmin@wizfreight.com";
		obj[1][1]="Singapore1234*";
		
		obj[2][0]="uaeadmin@wizfreight.com";
		obj[2][1]="UAE1234*";
		
		
		return obj;
	}
	
	@Test (dataProvider = "LoginData")
	public void login(String logid, String passw) throws InterruptedException 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://wizfreight.elyxr.ai/login");
		
		driver.findElement(By.id("login-user-id")).sendKeys(logid);
		driver.findElement(By.id("login-password")).sendKeys(passw);
		
		driver.findElement(By.id("login-button-submit"));
		
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	

}
