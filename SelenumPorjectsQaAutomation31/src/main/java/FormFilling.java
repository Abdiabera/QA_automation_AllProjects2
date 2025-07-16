

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormFilling {
	
	public static int randomID() {
		
		int id=(int) (Math.random()*10000);


		return id;
	}

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		
		driver.findElement(By.xpath("//input[@id='customer.firstName']")).sendKeys("John" + randomID());
		driver.findElement(By.xpath("//input[@id='customer.lastName']")).sendKeys("Doe");
		driver.findElement(By.xpath("//input[@id='customer.address.street']")).sendKeys("24 beker street");
		driver.findElement(By.xpath("//input[@id='customer.address.city']")).sendKeys("Sydney");
		driver.findElement(By.xpath("//input[@id='customer.address.state']")).sendKeys("NSW");
		driver.findElement(By.xpath("//input[@id='customer.address.zipCode']")).sendKeys("2148");
		driver.findElement(By.xpath("//input[@id='customer.phoneNumber']")).sendKeys("653698");
		driver.findElement(By.xpath("//input[@id='customer.ssn']")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@id='customer.username']")).sendKeys("John"+ randomID());
		driver.findElement(By.xpath("//input[@id='customer.password']")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@id='repeatedPassword']")).sendKeys("123456");
		driver.findElement(By.xpath("//input[@value='Register']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"leftPanel\"]/ul/li[4]/a")).click();
		driver.findElement(By.xpath("//input[@name='payee.name']")).sendKeys("Abdi" + randomID());
		driver.findElement(By.xpath("//input[@name='payee.address.street']")).sendKeys("76 chester ave");
		driver.findElement(By.xpath("//input[@name='payee.address.city']")).sendKeys("chelsea");
		driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[4]/td[2]/input")).sendKeys("MAss");
		driver.findElement(By.xpath("//input[@name='payee.address.zipCode']")).sendKeys("02151");
		driver.findElement(By.xpath("//*[@id=\"a70fe781-8f23-4bfb-9a71-34f882f00828\"]]")).sendKeys("6179818181");
		driver.findElement(By.xpath("//input[@name='payee.accountNumber']")).sendKeys("12345");
		
		
		
		
	}

}
