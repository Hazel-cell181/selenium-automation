import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	
	//ecommerce web testing

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		int j=0;
	
		//String[] names= {"Cauliflower","Beetroot", "Tomato", "Potato"};
		String[] vegiList= {"Cauliflower","Beetroot", "Tomato", "Potato"};
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
  List<WebElement> products= driver.findElements(By.cssSelector("h4.product-name"));
  	    
	  for( int i=0; i< products.size();i++)
	  {
		  String[] name= products.get(i).getText().split("-");
		  // System.out.println("veg name" + name);
		 String formattedName= name[0].trim();
		// System.out.println("formattedName veg name" + formattedName);
		  List<String> vegiLists= Arrays.asList(vegiList);
		  
		  if (vegiLists.contains(formattedName))
		  {
			  System.out.println("item matched  "+ formattedName);
			  
			  driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
			  j++;
			  if(j == vegiLists.size())
			  {
				  break;
			  }
		  } else {
			  System.out.println("item not matched  "+ formattedName);
		  }
  
	  }
  }
	


//for( int i=0; i< products.size();i++)
//{
	 // String name= products.get(i).getText();
	  
	 // if (name.contains("Cauliflower"))
	  //{
		  //driver.findElement(By.xpath("//button[text()='ADD TO CART']"));
		  //break;
	  }
