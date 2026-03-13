package Demo;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class e2e {

	public static void main(String[] args) throws InterruptedException {
		
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		String[] itemlist={"Cauliflower","Cucumber","Cucumber"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		
		for ( int i=0; i<products.size(); i++) {
			
			String[] name=products.get(i).getText().split("-");
			String formattedname = name[0].trim();
			List namelist=Arrays.asList(itemlist);
			
			if(namelist.contains(formattedname)) {
				for(int k=0; k<itemlist.length; k++) {
					if(itemlist[k].equals(formattedname)) {
						System.out.println("item matched"+ itemlist[k]);
						System.out.println("i"+ i);
						driver.findElement(By.xpath("//div[@class='product']["+(i+1)+"]/div[@class='stepper-input']/a[@class='increment']")).click();
					}
				}
			  driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
			}
			
		}
	}

}
