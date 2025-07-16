import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationTest {
	
	
	@Test
	public void method() {
		System.out.println("calling method");
		
	}
	@BeforeMethod
	public void  Methods (){
		System.out.print("calling Methods");
		
	}
	@AfterMethod
	public void method1() {
		System.out.println("calling method1");
	

}

	@AfterTest
	public void method2() {
		System.out.println("calling method2");
}
	
	@BeforeTest
	public void method3() {
		System.out.println("calling method3");
	
}

	@BeforeClass
	public void method4() {
		System.out.println("calling method4");
	
}

	@AfterClass
	public void method5() {
		System.out.println("calling method3");
	
}
	}