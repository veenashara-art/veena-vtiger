package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreateNewOrganizationsPage {
	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement organizationNameTF;

	@FindBy(xpath = "//input[@name='website']")
	private WebElement websiteTF;

	@FindBy(xpath = "//input[@name='employees']")
	private WebElement employeesTF;

	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industryDD;

	@FindBy(xpath = "//input[@name='phone']")
	private WebElement phoneTF;

	@FindBy(xpath = "//input[@name='email1']")
	private WebElement emailTF;

	@FindBy(xpath = "//input[@name='ship_city']")
	private WebElement shippingCityTF;

	@FindBy(xpath = "//input[@name='ship_state']")
	private WebElement shippingStateTF;

	@FindBy(xpath = "//input[@name='ship_country']")
	private WebElement shippingCountryTF;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;

	public CreateNewOrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrganizationNameTF() {
		return organizationNameTF;
	}

	public WebElement getWebsiteTF() {
		return websiteTF;
	}

	public WebElement getEmployeesTF() {
		return employeesTF;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getPhoneTF() {
		return phoneTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getShippingCityTF() {
		return shippingCityTF;
	}

	public WebElement getShippingStateTF() {
		return shippingStateTF;
	}

	public WebElement getShippingCountryTF() {
		return shippingCountryTF;

	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public void creatingNewOrganizationsPage(String orgName, String website, String noOfEmployees) {
		getOrganizationNameTF().sendKeys(orgName);
		getWebsiteTF().sendKeys(website);
		getEmployeesTF().sendKeys(noOfEmployees);
		getSaveButton().click();
	}

	public void creatingNewOrganizationsPage(String orgName, String website, String industry, String phone) {
		getOrganizationNameTF().sendKeys(orgName);
		getWebsiteTF().sendKeys(website);
		SeleniumUtility sl = new SeleniumUtility();
		sl.selectOptionByValue(getIndustryDD(), industry);
		getPhoneTF().sendKeys(phone);
		getSaveButton().click();
	}

	public void creatingNewOrganizationsPage(String orgName, String website, String phone, String email,

			String shippingCity, String shipppingState, String shippingCountry) {
		getOrganizationNameTF().sendKeys(orgName);
		getWebsiteTF().sendKeys(website);
		getPhoneTF().sendKeys(phone);
		getEmailTF().sendKeys(email);
		getShippingCityTF().sendKeys(shippingCity);
		getShippingStateTF().sendKeys(shipppingState);
		getShippingCountryTF().sendKeys(shippingCountry);
		getSaveButton().click();

	}
}
