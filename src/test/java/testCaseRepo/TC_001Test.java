package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplementation.class)
public class TC_001Test extends BaseClass

{
	@Test (groups = {"Somke","Sanity"})
    public void LE_001() throws EncryptedDocumentException,IOException
    {
		HomePage hp =new HomePage(driver);
		hp.clickOnLeadsMenu();
		//Assert.fail();
		
		LeadsPage lp =new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		ExcelUtility eUtil = new ExcelUtility();
		String fName =eUtil.getSingleCellDataFromExcel("Leads", 1,1);
		String lName =eUtil.getSingleCellDataFromExcel("Leads", 1,2);
		String company =eUtil.getSingleCellDataFromExcel("Leads", 1,3);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLeadPage(fName,lName,company);
		
    }
}
