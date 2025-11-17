package leads;


import java.io.IOException;
import java.sql.SQLException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.IPathConstant;
import pomRepository.CreatingNewLeadPage;
import pomRepository.HomePage;
import pomRepository.LeadInformationPage;
import pomRepository.LeadsPage;
/**  
* 
* @author Aaliya
*
*/
@Listeners(genericUtility.ListenerImplementationClass.class)
public class ToCreateALeadTest extends BaseClass {
	
	@Test(retryAnalyzer = genericUtility.RetryImplementationClass.class, priority=1, groups="regression")
	public void toCreateALeadAndVerifyTheLeadDetails() throws EncryptedDocumentException, IOException, SQLException {
		//Test Data
		String leadSalutation = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 17, 2);
		String leadFirstName = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 18, 2);
		String leadLastName = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 19, 2);
		String leadCompanyName = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 20, 2);
		String leadIndustry = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 21, 2);
		String leadassignedTo = eUtils.fetchStringDataFromExcel(IPathConstant.LEAD_SHEET_NAME, 23, 2);

		//Creating objects of all POM classes required
		HomePage home = new HomePage(driver);
		LeadsPage lead = new LeadsPage(driver);
		CreatingNewLeadPage createLead = new CreatingNewLeadPage(driver);
		LeadInformationPage leadInfo = new LeadInformationPage(driver);

		home.clickOnLeadModule();
		//Assert.fail();
		lead.clickOnLeadsPlusButton();
		//Assert.fail();
		createLead.selectSalutation(leadSalutation);
		createLead.enterFirstName(leadFirstName);
		createLead.enterLastName(leadLastName);
		createLead.enterCompanyName(leadCompanyName);
		createLead.selectIndustry(leadIndustry);
		createLead.clickOnGroupsRadioButton();
		createLead.selectAssignTo(leadassignedTo);
		createLead.clickOnSaveButton();
		
		String actualLeadInfo = leadInfo.verifyLeadsInfo(leadLastName);
		
		Assert.assertTrue(actualLeadInfo.contains(leadLastName));
		System.out.println("Pass: the Lead has been generated");
		
		//String dataFromDataBase = dbUtils.fetchDataFromDataBase(connection, "select * from lead;", 1);
		
		//System.out.println(dataFromDataBase);
	}

}

