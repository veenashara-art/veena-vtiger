package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice
{
	@Test
	public void strictLevelHardAssertion()
	{
		String expectedValue ="JAVA";
		String actualValue ="JAVA";
		System.out.println("Strict level hard assertion starts ");
		Assert.assertEquals(actualValue,expectedValue);
		//Assert.assertFalse(!actualValue.equals(expectedValue));
		System.out.println("Strict level hard assertion ends");
	}
	@Test
	public void containLevelHardAssertion()
	{
		String expectedValue ="Nandini";
		String actualValue ="Nadanium";
		System.out.println("Contain level hard assertion starts ");
		//Assert.assertEquals(actualValue.contains(expectedValue),true);
		Assert.assertTrue(actualValue.contains(expectedValue));
		System.out.println("Contain level hard assertion ends");
	}
 
}
