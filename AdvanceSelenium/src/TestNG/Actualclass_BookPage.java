package TestNG;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;




public class Actualclass_BookPage {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/books");
		
		
		BookPage bp = new BookPage(driver);
		Select sel = new Select(bp.getDropdown());
	    List<WebElement> allOption = sel.getOptions();
	    
	    int count= allOption.size();
	    
	    for (int i = 0; i < count; i++) {
	    	
	    	sel.selectByIndex(i);
			
		}
		
	    bp.getLinks().get(1).click();
	    
	    bp.getRegisterBtn().click();
	    
	    Thread.sleep(3000);
	    driver.quit();
		
		
	}

}
