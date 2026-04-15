package practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPractice {

	@Test
	public void softAssertion() {
		String expectedFood = "Baryani";
		String actualFood = "Chiken Baryani";
		System.out.println("Soft Assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(expectedFood, actualFood);
		s.assertTrue(actualFood.equals(expectedFood));
		System.out.println("Soft Assertion ends");
		s.assertAll();
	}
}
