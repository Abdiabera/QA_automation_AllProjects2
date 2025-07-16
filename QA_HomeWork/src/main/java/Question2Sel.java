import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Question2Sel {
	
	
	public static void main(String[] arg) {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.ministryoftesting.com/articles/websites-to-practice-testing");
	driver.findElement(By.xpath("//a[normalize-space()='software testing']")).click();
	
	
	
	
	
	
	
	}

}
