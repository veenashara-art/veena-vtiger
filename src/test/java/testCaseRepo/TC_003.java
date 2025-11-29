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
public class TC_003 extends BaseClass

{
	@Test(groups = { "Somke" })
	public void LE_003() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		ExcelUtility eUtil = new ExcelUtility();
		String lName = eUtil.getSingleCellDataFromExcel("Leads", 7, 1);
		String company = eUtil.getSingleCellDataFromExcel("Leads", 7, 2);
		String title = eUtil.getSingleCellDataFromExcel("Leads", 7, 3);
		String noOfEmp = eUtil.getSingleCellDataFromExcel("Leads", 7, 4);
		String mobile = eUtil.getSingleCellDataFromExcel("Leads", 7, 5);
		String city = eUtil.getSingleCellDataFromExcel("Leads", 7, 6);
		String state = eUtil.getSingleCellDataFromExcel("Leads", 7, 7);
		String country = eUtil.getSingleCellDataFromExcel("Leads", 7, 8);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLeadPage(lName, company, title, noOfEmp, mobile, city, state, country);

	}
}
