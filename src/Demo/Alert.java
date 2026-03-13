package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		driver.findElement(By.name("cusid")).sendKeys("Supriya");
	driver.findElement(By.name("submit")).click();
	Thread.sleep(3000);
	driver.switchTo().alert().dismiss();
	
	//driver.switchTo().alert().accept();
	//Thread.sleep(3000);
	//driver.switchTo().alert().accept();



	}

}
