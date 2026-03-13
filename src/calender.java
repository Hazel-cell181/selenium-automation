import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class calender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.path2usa.com/travel-companions");
		driver.findElement(By.xpath("//input[@id='form-field-travel_comp_date']")).click();

		List<WebElement> dates=driver.findElements(By.className(".flatpickr-day.today"));
		//grab common attribute in list and then iterat
		int count=driver.findElements(By.className(".flatpickr-day.today")).size();
		
		for ( int i=0; i<count;i++)
		{
		
			String text= driver.findElements(By.className(".flatpickr-day.today")).get(i).getText();
			if( text.equalsIgnoreCase("21"))
			{
				driver.findElements(By.className(".flatpickr-day.today")).get(i).click();
				break;
			}
	}

}
}