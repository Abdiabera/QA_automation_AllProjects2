package QamvnTestingAnnotation.QamvnTestingAnnotationAssertionIgnore;
import org.testng.SkipException;

import org.testng.annotations.Test;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class Enable_Ignore_Tests {
	
	@Test
	public void test1() {
		System.out.println("test1");
		
	}
	@Test(enabled=false)
	public void test2() {
		System.out.println("test2");
	}
	
	@Test(enabled = false)
	public void test3() {
		//throw new SkipException("Skipping this exception");
		
	}

}
