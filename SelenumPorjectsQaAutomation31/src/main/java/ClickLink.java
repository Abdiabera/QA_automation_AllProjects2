

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickLink {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Privacy")).click();
		//driver.findElements(By.xpath("https://login.salesforce.com/?locale=in"));
		
		
	}

}
