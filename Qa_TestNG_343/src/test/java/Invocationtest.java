import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class Invocationtest {
	
	@Test(invocationCount =5)
	public void method() {
		System.out.print("calling Method");
	}

}
