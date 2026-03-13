package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionTest {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Actions a= new Actions(driver);
		WebElement ele= driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		a.moveToElement(ele).build().perform();
		WebElement ele1= driver.findElement(By.id("twotabsearchtextbox"));
		a.moveToElement(ele1).click().keyDown(Keys.SHIFT).sendKeys("watch").build().perform();
//		a.moveToElement(ele1).doubleClick().build().perform();
		a.moveToElement(driver.findElement(By.id("nav-search-submit-button"))).click().build().perform();
//		a.moveToElement(driver.findElement(By.xpath("//span[contains(text(),'Casio Unisex F-108WH-1ACF Big Square Digital Displ')]"))).click().build().perform();
		driver.close();
	}

}
