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
public class TC_004 extends BaseClass

{
	@Test (groups = {"Regression","Sanity"})
    public void ORG_001() throws EncryptedDocumentException,IOException,InterruptedException
    {
		HomePage hp =new HomePage(driver);
		hp.clickOnOrganizationMenu();
		//Assert.fail();//to get screenshot to fail method forcefully we use Assert.fail(); TO UNDERSTAND LISTENERS
		JavaUtility jUtil=new JavaUtility();
		
		OrganizationsPage op =new OrganizationsPage(driver);
		op.clickOnCreateNewOrganizationsIcon();
		
		ExcelUtility eUtil = new ExcelUtility();
		String orgName =eUtil.getSingleCellDataFromExcel("Organizations", 1,1);
		String website =eUtil.getSingleCellDataFromExcel("Organizations", 1,2);
		String employees =eUtil.getSingleCellDataFromExcel("Organizations", 1,3);
		
		int randomNum = jUtil.generateRandomNumber(10000);//since we cannot create organisation with same name ,concatination
		CreateNewOrganizationsPage cnlp = new CreateNewOrganizationsPage(driver);
		cnlp.creatingNewOrganizationsPage(orgName+randomNum,website,employees);
		Thread.sleep(5000);
    }
}
