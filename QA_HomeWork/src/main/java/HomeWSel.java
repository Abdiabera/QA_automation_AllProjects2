

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;





public class HomeWSel {

	public static void main(String[] args) throws InterruptedException {
		

		

		WebDriver driver= new ChromeDriver(); // launch the browser
		
		
	driver.manage().window().maximize();
		
		driver.get("https://www.google.com"); // navigate to the url
		WebElement mainMenu=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		mainMenu.sendKeys("Selenium");
		Actions act =new Actions(driver);
		act.moveToElement(mainMenu).build().perform();//mouse hover
		
		
	
		
		
		
		

}
	
}