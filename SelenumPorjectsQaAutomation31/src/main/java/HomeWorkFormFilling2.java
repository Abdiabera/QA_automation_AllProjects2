
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HomeWorkFormFilling2 {
	
	public static int randomID() {
		
		int id=(int) (Math.random()*10000);


		return id;
	}

	public static void main(String[] args) throws InterruptedException {

		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.get("https://login.salesforce.com/?locale=in");
		driver.findElement(By.xpath("//a[@id='privacy-link']")).click();
		
		Set<String> wins=driver.getWindowHandles();
		 Iterator<String> it =wins.iterator(); 
		 String win1=it.next();
		 String win2=it.next();
		
		System.out.println(wins.size());
		driver.switchTo().window(win2);
		driver.findElement(By.xpath("//a[normalize-space()='Our Story']")).click();
		//driver.quit();
		
		//driver.get("https://www.salesforce.com/in/form/signup/sales-ee/?d=topnav2-btn-ft");
		
		driver.findElement(By.xpath("//input[@id='UserFirstName-nPxf']")).sendKeys("Abdi" + randomID());
		driver.findElement(By.xpath("//input[@id='UserLastName-zJqB']")).sendKeys("Abera" +randomID());
		driver.findElement(By.xpath("//input[@id='UserTitle-PMdp']']")).sendKeys("SoftwareDeveloper");
		driver.findElement(By.xpath("//span[normalize-space()='Next']']")).click();
		
		driver.findElement(By.xpath("Try for free")).click();
		
		//driver.findElement(By.xpath("//input[@id='UserFirstName-nPxf']")).sendKeys("Abdi" + randomID());
		
WebElement dropdown=driver.findElement(By.xpath("//select[@id='CompanyEmployees-qpdt']"));
		
		Select sel =new Select(dropdown);
		
		sel.selectByIndex(1);
		Thread.sleep(2000);
		
		
		//driver.findElement(By.xpath("//input[@id='customer.address.street']")).sendKeys("24 beker street");
		//driver.findElement(By.xpath("//input[@id='customer.address.city']")).sendKeys("Sydney");
		//driver.findElement(By.xpath("//input[@id='customer.address.state']")).sendKeys("NSW");
		//driver.findElement(By.xpath("//input[@id='customer.address.zipCode']")).sendKeys("2148");
		//driver.findElement(By.xpath("//input[@id='customer.phoneNumber']")).sendKeys("653698");
		//driver.findElement(By.xpath("//input[@id='customer.ssn']")).sendKeys("123456");
		//driver.findElement(By.xpath("//input[@id='customer.username']")).sendKeys("John"+randomID());
		//driver.findElement(By.xpath("//input[@id='customer.password']")).sendKeys("123456");
		//driver.findElement(By.xpath("//input[@id='repeatedPassword']")).sendKeys("123456");
		//driver.findElement(By.xpath("//input[@value='Register']")).click();
		
		
	}

}
