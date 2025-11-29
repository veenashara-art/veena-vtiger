package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import genericUtility.SeleniumUtility;

/**
 * this is creating new lead page POM class
 * 
 * @author veena
 * @version 05-11-2025
 */
public class CreatingNewLeadPage {
	@FindBy(xpath = "//input[@name='firstname']")
	private WebElement firstNameTF;
	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastNameTF;

	@FindBy(xpath = "//input[@name='company']")
	private WebElement companyNameTF;
	@FindBy(xpath = "//input[@id='designation']")
	private WebElement titleTF;
	@FindBy(xpath = "//select[@name='leadsource']")
	private WebElement leadsourceOption;
	@FindBy(xpath = "//input[@id='mobile']")
	private WebElement mobileTF;
	@FindBy(xpath = "//input[@id='noofemployees']")
	private WebElement numOfEmployeesTF;
	@FindBy(xpath = "//input[@id='city']")
	private WebElement cityTF;
	@FindBy(xpath = "//input[@id='state']")
	private WebElement stateTF;
	@FindBy(xpath = "//input[@id='country']")
	private WebElement countryTF;
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTF() {
		return firstNameTF;
	}

	public WebElement getLastNameTF() {
		return lastNameTF;
	}

	public WebElement getCompanyNameTF() {
		return companyNameTF;
	}

	public WebElement getTitleTF() {
		return titleTF;
	}

	public WebElement getLeadsourceOption() {
		return leadsourceOption;
	}

	public WebElement getMobileTF() {
		return mobileTF;
	}

	public WebElement getNumOfEmployeesTF() {
		return numOfEmployeesTF;
	}

	public WebElement getCityTF() {
		return cityTF;
	}

	public WebElement getStateTF() {
		return stateTF;
	}

	public WebElement getCountryTF() {
		return countryTF;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void createNewLeadPage(String fname, String lname, String cname) {

		getFirstNameTF().sendKeys(fname);
		getLastNameTF().sendKeys(lname);
		getCompanyNameTF().sendKeys(cname);
		getSaveBtn().click();
	}

	public void createNewLeadPage(String lname, String cname, String title, String leadSource, String mobile) {
		getLastNameTF().sendKeys(lname);
		getCompanyNameTF().sendKeys(cname);
		getTitleTF().sendKeys(title);
		SeleniumUtility sl = new SeleniumUtility();
		sl.selectOptionByValue(getLeadsourceOption(), leadSource);
		getMobileTF().sendKeys(mobile);
		getSaveBtn().click();
	}

	public void createNewLeadPage(String lname, String cname, String title, String noOfEmp, String mobile, String city,

			String state, String country) {
		getLastNameTF().sendKeys(lname);
		getCompanyNameTF().sendKeys(cname);
		getTitleTF().sendKeys(title);
		getNumOfEmployeesTF().sendKeys(noOfEmp);
		getMobileTF().sendKeys(mobile);
		getCityTF().sendKeys(city);
		getStateTF().sendKeys(state);
		getCountryTF().sendKeys(country);
		getSaveBtn().click();
	}
}