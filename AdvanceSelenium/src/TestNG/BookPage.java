package TestNG;

import java.util.List;

import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class BookPage {
	
	
	public BookPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "products-orderby")
	private WebElement dropdown;
	
	@FindBy(tagName = "a")
	  private List<WebElement> links;
	
	@FindAll({@FindBy(partialLinkText = "Register"),@FindBy(className = "ico-register"),@FindBy(xpath = "//a[@href='/register']")})
	private WebElement registerBtn;

	public WebElement getDropdown() {
		return dropdown;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}

	public List<WebElement> getLinks() {
		return links;
	}
	

}
