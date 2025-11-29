package practice;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class SoftAssertionPractice

{
	@Test
	public void strictLevelHardAssertion()
	{
		String expectedValue ="Selenium";
		String actualValue ="selenium";
		System.out.println("Strict level Soft assertion starts ");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualValue, expectedValue);
		s.assertAll();
		//Assert.assertFalse(!actualValue.equals(expectedValue));
		System.out.println("Strict level hard assertion ends");
	}
	@Test
	public void containLevelHardAssertion()
	{
		String expectedValue ="don";
		String actualValue ="London";
		System.out.println("Contain level hard assertion starts ");
		//Assert.assertEquals(actualValue.contains(expectedValue),true);
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualValue, expectedValue);
		//s.assertEquals(actualValue.contains(expectedValue)false);
		System.out.println("Contain level hard assertion ends");
		s.assertAll();
	}
 
}

