package practice;

import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;

@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {
	
	@Test (priority = 5)
	public void nischithWakes() {
		//Assert.fail();
		System.out.println("Good orning Nischith");
	}
	
	@Test(priority = 2, dependsOnMethods = {"nischithWakes","nischithChats"})
	public void nischithEats(){
		System.out.println("Eats Mysure Pak");
	}
	
	@Test(priority = 3, invocationCount = 0)
	public void nischithMakesReels() {
		System.out.println("FAAAAAHHHH");
	}
	
	
	@Test(priority = 4, enabled = false)
	public void nischithSleeps() {
		System.out.println("Good night nischith");
	}
	
//	@Ignore
	@Test(priority = -2)
	public void nischithChats() {
		System.out.println("I love you sai Pallivi");
	}
}
