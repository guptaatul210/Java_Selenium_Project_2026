package AUTOMATION_TEST;

import org.testng.annotations.Test;

public class Runner {
	
	@Test(priority = 1)
	public void g() {
		System.out.println("Test");
	}
	@Test(priority = 0)
	public void h() {
		System.out.println("Test");
	}

}
