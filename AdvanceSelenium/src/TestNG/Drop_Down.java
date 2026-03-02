package TestNG;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Drop_Down {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); 
		driver.get("https://demowebshop.tricentis.com/books"); 
		
		WebElement dd= driver.findElement(By.id("products-orderby"));
		
		Select sel = new Select(dd);
		List<WebElement> allOptions =sel.getOptions();
		int count = allOptions.size();
		System.out.println(count);
		
		for(int i=0;i<count; i++) {
			driver.findElement(By.id("products-orderby"));
			Select sel2 = sel; new Select(dd);
			sel.selectByIndex(1);
			}
		
		
		Thread.sleep(3000);
		driver.quit();
	
	}

}
