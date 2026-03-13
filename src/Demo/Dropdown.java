package Demo;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
	
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		//Static Dropdown
		//specify the locator for select on static dropdown
		WebElement staticdropdown=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		//Create an object for select class to use the method of select class
		Select dropdown= new Select(staticdropdown); 
		//Ist method
		dropdown.selectByValue("AED");
		// select option by default
	System.out.println(dropdown.getFirstSelectedOption().getText());
	//2nd method
	dropdown.selectByIndex(1);
	System.out.println(dropdown.getFirstSelectedOption().getText());
		
	driver.findElement(By.id("divpaxinfo")).click();
	Thread.sleep(2000);

int i=1;
while(i<4)
	{
	
			driver.findElement(By.id("hrefIncChd")).click();
			i++;
		}
	driver.findElement(By.id("btnclosepaxoption")).click();
	
	//Dyanmic Dropdown
	driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='DEL']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='CJB']")).click();
	
	
	//Autosuggestive Dropdown:
	
	driver.findElement(By.id("autosuggest")).sendKeys("Aus");	
	Thread.sleep(2000);
	//css by parent to child method use space b/w parent- child
	List<WebElement> options=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
	 
	 for (WebElement option: options)
	 {
		  if (option.getText().equalsIgnoreCase("Australia"))
		  {
			  option.click();
			  break;
		  }
		 
	 }
	 
	 
	
	
	
	}

}
