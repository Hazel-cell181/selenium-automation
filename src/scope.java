import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
	WebElement footdriver=driver.findElement(By.id("gf-BIG"));// limiting webdriver scope
	System.out.println(footdriver.findElements(By.tagName("a")).size());
	WebElement columndriver=footdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
	System.out.println(columndriver.findElements(By.tagName("a")).size());
	
	for (int i=1; i<columndriver.findElements(By.tagName("a")).size(); i++)
	{
	
		 String clickontab=Keys.chord(Keys.CONTROL, Keys.ENTER);
		columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickontab);
	}

	Set <String> abc= driver.getWindowHandles();
	Iterator<String> it= abc.iterator();
	while(it.hasNext())
	{
	driver.switchTo().window(it.next());
	System.out.println(driver.getTitle());
	}
	}
}
