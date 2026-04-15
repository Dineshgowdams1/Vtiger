package practice;

import org.testng.Assert;
import org.testng.annotations.Test;


public class HardAssertionPractice {
	
	@Test
	public void strictLevelcomparison() {
	String epectedName = "Ramu";
	String actualName = "Ramu";
	System.out.println("Hard Assertion starts");
	Assert.assertEquals(actualName, epectedName);
	Assert.assertEquals(actualName.equals(epectedName),true);
	System.out.println("Hard Assertion mid");
	Assert.assertFalse(actualName.equals(epectedName));
	Assert.assertTrue(actualName.contains(epectedName));
	System.out.println("Hard Assertion ends");
	}
}
