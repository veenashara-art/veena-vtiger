package practice;

import org.testng.annotations.Test;

public class TestNGPractice {
	@Test(priority=1)
	public void createUser()
	{
		System.out.println("user created");
	}
	
	@Test(priority=2, dependsOnMethods = {"createUser"})
	public void modifyUser()
	{
		System.out.println("user modified");
	}
	

}
