package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a HomePage POM class
 * @author Veena
 * @version 05.11.2025
 */

public class LeadsPage 
{

	  //locating the WebElements
		
		@FindBy(xpath = "//img[@title = 'Create Lead...']") 
		private WebElement CreateNewLeadIcon;
		
		//initializing the WebElements
		
		public LeadsPage(WebDriver driver)
		{
	      PageFactory.initElements(driver,this);
		}
			
		//public getter methods
		
		public WebElement getCreateNewLeadIcon()
		{
	      return CreateNewLeadIcon;
		}
	// utilizing the WebElements
		/**
		 * This is a bussiness library to perform login operation to the web application
		 * @param UN
		 * @param PWD
		 * */
		public void clickOnCreateNewLeadIcon()
		{
			getCreateNewLeadIcon().click();
		}
		}

