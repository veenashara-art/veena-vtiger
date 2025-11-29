package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
@Listeners(genericUtility.ListenersImplementation.class)
public class TC_002 extends BaseClass

{
	@Test (groups = {"Somke","Sanity"})
    public void LE_002() throws EncryptedDocumentException,IOException
    {
		HomePage hp =new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp =new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		ExcelUtility eUtil = new ExcelUtility();
		
		String lName =eUtil.getSingleCellDataFromExcel("Leads", 4,1);
		String company =eUtil.getSingleCellDataFromExcel("Leads", 4,2);
		String title =eUtil.getSingleCellDataFromExcel("Leads", 4,3);
		String leadSource =eUtil.getSingleCellDataFromExcel("Leads", 4,4);
		String mobile =eUtil.getSingleCellDataFromExcel("Leads", 4,5);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLeadPage(lName,company,title,leadSource,mobile);
		
    }
}
