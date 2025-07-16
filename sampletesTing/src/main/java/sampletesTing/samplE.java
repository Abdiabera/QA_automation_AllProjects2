package sampletesTing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class samplE {
	public static void main(String[] arg) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ministryoftesting.com/articles/websites-to-practice-testing");
		driver.findElement(By.xpath("//a[normalize-space()='software testing']")).click();
		
		
		
		}
		
		
	}
	
