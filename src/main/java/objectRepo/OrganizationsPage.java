package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage 
{
 //Declaring the Web element
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createNewOrganizationsIcon;
	
// Initializing the Web Element
	public  OrganizationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	//public getter method
	public WebElement getCreateNewOrganizationsIcon()
	{
		return createNewOrganizationsIcon;
	}
	
//Utilizing the web elements
	
	
	public void clickOnCreateNewOrganizationsIcon()
	{
		getCreateNewOrganizationsIcon().click();
		
	}
	}

