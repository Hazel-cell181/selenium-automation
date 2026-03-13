package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class action {

	public static void main(String[] args) throws InterruptedException {
		
		//specify the driver location
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//specify the URL of the webpage
		driver.get("https://www.nykaa.com/");
		//create an object for the Actions class and pass the driver argument 
		Actions a = new Actions(driver);
		//specify the locator to move on webpage
		WebElement ele= driver.findElement(By.cssSelector("a[href='https://www.nykaa.com/sp/hair-sale-page/hair-sale']"));
		//pass the locator used for movement that has to be searched in the website
		a.moveToElement(ele).build().perform();
		//specify the locator of the search box
		WebElement ele1= driver.findElement(By.name("search-suggestions-nykaa"));
		//pass the product name that has to be searched in the website
		a.moveToElement(ele1).click().keyDown(Keys.SHIFT).sendKeys("watch").build().perform();
		//pass the product name and double click that has to be searched in the website
		a.moveToElement(ele1).click().doubleClick().build().perform();
		//for right click 
		//a.moveToElement(ele1).context,Click().build().perform();
		
		
		
	

	}
}



