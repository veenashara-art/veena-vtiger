package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * this is a homepage POM class
 * 
 * @author QSP
 * @VERSION 05-11-2025
 */
public class HomePage {
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Organizations']")
	private WebElement organizationMenu;
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signOutOption;

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationMenu() {
		return organizationMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignOutOption() {
		return signOutOption;
	}

	/**
	 * THIS IS BUSINESS LIBRARY TO CLICK ON LEADSMANU
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}

	/**
	 * THIS IS BUSINESS LIBRARY TO CLICK ON ORGANIZATION MENU
	 */
	public void clickOnOrganizationMenu() {
		getOrganizationMenu().click();
	}

	/**
	 * THIS IS BUSINESS LIBRARY TO SIGNOUT OPERATION
	 * 
	 * @throws InterruptedException
	 */
	public void signOutOperation(WebDriver driver) throws InterruptedException {
		SeleniumUtility sl = new SeleniumUtility();
		sl.mouseHoveringOperation(driver, getAccountsIcon());
		Thread.sleep(2000);
		getSignOutOption().click();
	}
}