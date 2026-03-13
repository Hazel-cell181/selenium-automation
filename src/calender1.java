
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class calender1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.path2usa.com/travel-companions");
		driver.findElement(By.xpath("//input[@id='form-field-travel_comp_date']")).click();
		
	}

}
