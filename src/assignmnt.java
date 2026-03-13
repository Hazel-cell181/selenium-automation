import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions; 

public class assignmnt {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://ansoftt.com/");
		Thread.sleep(3000);
		Actions a= new Actions(driver);
		
		a.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='BUY NOW!']"))).build().perform();
		driver.findElement(By.xpath("//a[@href='/PriceERP']")).click();
		Thread.sleep(3000);
List<WebElement>options= driver.findElements(By.cssSelector("div[class='price_item'] a"));
int i=0;
for (WebElement option:options)
{
	if(i == 0) {
		option.click();
		i++;
	}
	
}
driver.findElement(By.cssSelector("input[name='firstName']")).sendKeys("ABC");
driver.findElement(By.cssSelector("input[name*='lastName']")).sendKeys("XYZ");
driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@gmail.com");
driver.findElement(By.cssSelector("input[name*='password']")).sendKeys("ABC@123");
driver.findElement(By.xpath("//button[@type='submit']")).click();

		
	}

}
