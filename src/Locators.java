import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://test-hrms.successive.work");
		//driver.findElement(By.name("email")).sendKeys("admin@admin.com");
		//driver.findElement(By.cssSelector("input[type='password']")).sendKeys("1203456");
		driver.findElement(By.tagName("button")).click();
		//driver.findElement(By.linkText("Forgot Password?")).click();
		//driver.findElement(By.xpath("//input[@type='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("submit")).click();
		//driver.findElement(By.xpath(//form/input(0))).sendKeys();		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		//driver.findElement(By.name("Login")).click();
	 // driver.findElement(By.className("login-button")).click();
				
				driver.findElement(By.cssSelector("#inputemail")).sendKeys("admin@admin.com");
				driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("123456");
				
		
		
		
		
		
		
	}
}

