import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class IgnoreTest {
	
	@Test
	public void method1() {
		System.out.println("Classing Method1");
	}
    @Test(enabled = false)
	public void method2() {
		System.out.println("Classing Method2");
	}
     @Test(enabled = false)
	public void method3() {
		System.out.println("Classing Method3");
	}
     @Test(enabled =true)
	public void method4() {
		System.out.println("Classing Method4");
	}
     @Test(enabled = true)
	public void method5() {
		System.out.println("Classing Method5");
	}
     @Test(invocationCount =10)
	public void method6() {
		System.out.println("Classing Method6");
	}

}
