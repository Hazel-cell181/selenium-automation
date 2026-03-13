package Demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot {

	public static void main(String[] args) throws IOException {
System.setProperty("webdriver.chrome.driver","C:/Users/supriya/Documents/chromedriver_win32/chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		for (int i=1; i<=3; i++)
//		{
//			String abc = "C:\\Users\\supriya\\Desktop\\supriya\\next_"+ i +".png";
//			myPrint(driver, "C:\\Users\\supriya\\Desktop\\supriya\\next_"+ i +".png");
//		}
		myPrint(driver, "C:\\Users\\supriya\\Desktop\\supriya\\next_1.png");
		myPrint(driver, "C:\\Users\\supriya\\Desktop\\supriya\\next_1.png");
		myPrint(driver, "C:\\Users\\supriya\\Desktop\\supriya\\next_1.png");
		myPrint(driver, "C:\\Users\\supriya\\Desktop\\supriya\\next_1.png");

		driver.close();		
	}
	
	public static void myPrint(WebDriver driver, String fileNam) throws IOException {
		File dest= new File(fileNam);
		TakesScreenshot tc= (TakesScreenshot) driver;
		File src= tc.getScreenshotAs(OutputType.FILE);	
		FileHandler.copy(src,dest);
        System.out.println("Screenshot " + fileNam + " captured.");
	}


}
