package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import objectRepo.CreateNewOrganizationsPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;
@Listeners(genericUtility.ListenersImplementation.class)
public class TC_006 extends BaseClass

{
	@Test (groups = {"Smoke"})
    public void ORG_003() throws EncryptedDocumentException,IOException,InterruptedException
    {
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizationMenu();
		JavaUtility jUtil=new JavaUtility();
		
		OrganizationsPage op =new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationsIcon();
		
		ExcelUtility eUtil = new ExcelUtility();
		
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations",7,1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations",7,2);
		String phone =eUtil.getSingleCellDataFromExcel("Organizations",7,3);
		String email =eUtil.getSingleCellDataFromExcel("Organizations",7,4);
		String shipCity =eUtil.getSingleCellDataFromExcel("Organizations",7,5);
		String shipState =eUtil.getSingleCellDataFromExcel("Organizations",7,6);
		String shipCountry =eUtil.getSingleCellDataFromExcel("Organizations",7,7);
		
		int randomNum = jUtil.generateRandomNumber(10000);//since we cannot create organisation with same name ,concatination
		CreateNewOrganizationsPage cnop = new CreateNewOrganizationsPage(driver);
		cnop.creatingNewOrganizationsPage(orgName+randomNum,website,phone,email,shipCity,shipState,shipCountry);
		Thread.sleep(5000);
    }
}
