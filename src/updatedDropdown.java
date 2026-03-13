import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class updatedDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
		driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
		
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		
		
	int i=0; 
	while(i<5)
	{
		driver.findElement(By.id("hrefIncAdt")).click();
		// System.out.print(i);
		i++;
	}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		// Dyanmic dropdown
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("(//a[@value='IXG'])[2]")).click();
		
		
		// parent to child dyanmic dropdown
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']// a[@value='MAA']")).click();
		
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight")).click();
		
		//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());		
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
	System.out.println (driver.findElement(By.id("Div1")).getAttribute("style"));
	System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
	//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());		
	driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
	//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));

if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
{

	System.out.println("it is enabled");
}

else
{
	System.out.println("its disabled");
}
	
		
		
	}

}
