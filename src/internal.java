


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class internal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");



		WebDriver driver = new ChromeDriver();
		driver.get("https://vin.eazework.com/Login/");
	
		driver.findElement(By.cssSelector("#txtLogin")).sendKeys("Supriya");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("098");
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector("#btnLogin")).click();
		driver.findElement(By.cssSelector("#chkRememberMe")).click();
		
  	
		
		
	}
	}

