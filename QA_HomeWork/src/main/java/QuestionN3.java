import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*Launch the Chrome browser and open the URL "https://omayo.blogspot.com/".
Navigate to a dropdown menu on the left(Older Newsletter) and select an option with the value "doc1".*/
public class QuestionN3 {
	
	
	public static void main(String[] arg) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();

		Thread.sleep(2000);
		driver.findElement(By.linkText("doc1")).click();
	}

}
