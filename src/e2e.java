

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class e2e {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		Thread.sleep(2000);
		
driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']// a[@value='ATQ']")).click();
		
driver.findElement(By.cssSelector(".ui-state-highlight")).click();
driver.findElement(By.id("Div1")).getAttribute("style");
driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
driver.findElement(By.id("divpaxinfo")).click();
Thread.sleep(2000);

for (int i=0;i<2; i++)
{
	if(i != 0) {
		driver.findElement(By.id("hrefIncAdt")).click();
	}
	driver.findElement(By.id("hrefIncChd")).click();
System.out.println(i);
}

driver.findElement(By.id("btnclosepaxoption")).click();

WebElement staticdropdown=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
Select dropdown= new Select(staticdropdown);
dropdown.selectByVisibleText("AED");
driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
driver.findElement(By.id("autosuggest")).sendKeys("ind");
Thread.sleep(3000);
List<WebElement> options=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
for (WebElement option:options)
{
	boolean TextMatch=  option.getText().equalsIgnoreCase("India");
	// syn.out.println(TextMatch);
	if( TextMatch) {
		option.click();
	
	}	
}

driver.findElement(By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")).click();






	}

}
