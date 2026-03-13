import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

	public class SelIntroduction {

		public static void main(String[] args) {
			
		//ChromeDriver driver= new ChromeDriver();
			
	System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://dynamic.vineretail.com/eRetailWeb/eRetailLogin.action");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
	
		
			

		    

		}

	}
