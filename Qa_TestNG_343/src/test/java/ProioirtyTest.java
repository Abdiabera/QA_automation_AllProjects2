import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ProioirtyTest {
	@Test
	public void method() {
		System.out.println("calling method");
		
	}
	@Test(priority = 1)
	public void  Methods (){
		System.out.print("calling Methods");
		
	}
	@Test(priority = 2)
	public void method1() {
		System.out.println("calling method1");
	

}

	@Test(priority = 3)
	public void method2() {
		System.out.println("calling method2");
}
	
	@Test(priority = 4)
	public void method3() {
		System.out.println("calling method3");
	
}

	@Test(priority = 5)
	public void method4() {
		System.out.println("calling method4");
	
}

	@Test(priority = 6)
	public void method5() {
		System.out.println("calling method3");
	
}

}
