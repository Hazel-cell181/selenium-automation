import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class URL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		int alllink= driver.findElements(By.tagName("a")).size();
		System.out.print(alllink);
		
		//count link on footer selection
		
	//Webelement footer driver= driver.findElement(By.id("so on")); limiting webdriver scope
		//footer driver.findelement ((By.tagName("a")).size();
	}

}
