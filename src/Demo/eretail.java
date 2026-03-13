package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class eretail {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://vin.eazework.com/Login/");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("#txtLogin")).sendKeys("Supriya");
		driver.findElement(By.cssSelector("#Password")).sendKeys("Jan@#0312");
		WebElement BtnLogin = driver.findElement(By.id("btnLogin"));
		//BtnLogin.click();
		//int allink= driver.findElements(By.tagName("a")).size();
		//System.out.println(allink);
		//Thread.sleep(3000);
		//System.out.print(">>>>>>>" + BtnLogin.getAttribute("value"));
		if(BtnLogin.getAttribute("value").equalsIgnoreCase("Login")) {
			Thread.sleep(2000);
			BtnLogin.click();
		}	
		if(BtnLogin.getAttribute("value").equalsIgnoreCase("Force Login")) {
			BtnLogin.click();
		}
	

		
		
		//if (BtnLogin.getAttribute("value").equalsIgnoreCase("Force Login")) {
			//BtnLogin.click();
		//}
		 //Actions a= new Actions(driver);		
	}
	
}