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
public class TC_005 extends BaseClass

{
	@Test (groups = {"Regression"})
    public void ORG_002() throws EncryptedDocumentException,IOException,InterruptedException
    {
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizationMenu();
		
		JavaUtility jUtil=new JavaUtility();
		
		OrganizationsPage op =new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationsIcon();
		
		ExcelUtility eUtil = new ExcelUtility();
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations", 4,1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations", 4,2);
		String industry =eUtil.getSingleCellDataFromExcel("Organizations", 4,3);
		String phone =eUtil.getSingleCellDataFromExcel("Organizations", 4,4);
		
		int randomNum = jUtil.generateRandomNumber(10000);//since we cannot create organisation with same name ,concatination
		
		CreateNewOrganizationsPage cnlp = new CreateNewOrganizationsPage(driver);
		cnlp.creatingNewOrganizationsPage(orgName+randomNum,website,industry,phone);
		Thread.sleep(5000);
    }
}
