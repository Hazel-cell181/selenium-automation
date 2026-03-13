package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test1 {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		//driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.navigate().to("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.navigate().forward();
		driver.navigate().back();
		driver.close();

	}

}
