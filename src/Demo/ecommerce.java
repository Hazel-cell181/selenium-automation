package Demo;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ecommerce {


	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		int j=0;
		String[] list= {"Cauliflower","Cucumber","Cucumber"};		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
	   List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
	   for (int i=0; i< products.size();i++) {
		
		String[] name= products.get(i).getText().split("-");
		String formattedname= name[0].trim();
		List namelist=Arrays.asList(list);
		
		if(namelist.contains(formattedname)) {
			int countA = 2 ;
			// j++;
			System.out.println("item matched  "+ formattedname);
			 driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
			 
			 if(j==namelist.size()) {
				 break;
			 }
				
			 } else {
				 System.out.println("item not matched  "+ formattedname);
			 }
		}
	   }
	   
	   
	   

		

	}

