package Demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavExecutor2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	JavascriptExecutor js=(JavascriptExecutor) driver; 
	js.executeScript("window.scrollBy(0,500)");
	//js.executeScript("document.querySelector('.table[name='courses']').scrollTop=5000");
	List<WebElement> values= driver.findElements(By.xpath(" //tbody/tr[4]/td[4]"));
	
	for ( int i=0; i< values.size(); i++)
	{
	
	System.out.println(Integer.parseInt((values.get(i).getText())));

	}
	}

}
