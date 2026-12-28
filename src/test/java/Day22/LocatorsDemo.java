package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.demoblaze.com/index.html");
		
		// driver.get("https://www.w3schools.com/");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.id("tnb-google-search-input")).sendKeys("Java");
		
		//boolean LogoisDisplayed = driver.findElement(By.id("nava")).isDisplayed();
		
		//System.out.println(LogoisDisplayed);
		
		driver.findElement(By.linkText("Monitors")).click();
		
		driver.findElement(By.partialLinkText("Moni")).click();
		
		// we can use By.name locator same like By.id
		
		//driver.close();
		//driver.quit();

	}

}
