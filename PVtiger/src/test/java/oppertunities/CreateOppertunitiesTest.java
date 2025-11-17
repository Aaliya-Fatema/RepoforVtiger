package oppertunities;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.IPathConstant;
import pomRepository.CampaignInformationPage;
import pomRepository.CampaignPage;
import pomRepository.CreatingNewCampaignPage;
import pomRepository.CreatingNewOppertunitiesPage;
import pomRepository.CreatingNewOrganizationsPage;
import pomRepository.HomePage;
import pomRepository.OppertunitiesInformationPage;
import pomRepository.OppertunitiesPage;
import pomRepository.OrganizationsInformationPage;
import pomRepository.OrganizationsPage;
@Listeners(genericUtility.ListenerImplementationClass.class)
public class CreateOppertunitiesTest extends BaseClass {
	@Test(retryAnalyzer = genericUtility.RetryImplementationClass.class, priority=1, groups="smoke")
	public void createOppertunitiesAndVerifyOppertunitiesInformationTest() throws EncryptedDocumentException, IOException, InterruptedException {
		int randomNo=jUtils.generateRandomNo(100);
		String organizationsName=eUtils.fetchStringDataFromExcel(IPathConstant.OPPERTUNITIES_SHEET_NAME, 18, 2)+randomNo;
	    
	    String campaignName=eUtils.fetchStringDataFromExcel(IPathConstant.OPPERTUNITIES_SHEET_NAME, 23, 2);
	    String oppertunitiesName=eUtils.fetchStringDataFromExcel(IPathConstant.OPPERTUNITIES_SHEET_NAME, 27, 2);
	    
	    	HomePage home=new HomePage(driver);
	    	OrganizationsPage organization= new OrganizationsPage(driver);
	    	CreatingNewOrganizationsPage createOrganization = new CreatingNewOrganizationsPage(driver);
	    	OrganizationsInformationPage organizationInfo= new OrganizationsInformationPage(driver);
	    	
	    	CampaignPage campaign = new CampaignPage(driver);
	    	CreatingNewCampaignPage createCampaign = new CreatingNewCampaignPage(driver);
	    	CampaignInformationPage campaignInfo= new CampaignInformationPage(driver);
	    	
	    	OppertunitiesPage oppertunities= new OppertunitiesPage(driver);
	    	CreatingNewOppertunitiesPage createOppertunities= new CreatingNewOppertunitiesPage(driver);
	    	OppertunitiesInformationPage oppertunitiesInfo = new OppertunitiesInformationPage(driver);
	    	
	    	/**
	    	 * Task of organization
	    	 */
	    	home.clickOnOrganizationsModule();
	    	organization.clickOnOrganizationsPlusButton();
	    	
	    	createOrganization.enterOrganizationsName(organizationsName);
	    	createOrganization.clickOnSaveButton();
	    	
	    	String actualOrganizationName=organizationInfo.verifyOrganizationsInfo(organizationsName);
	    	Assert.assertTrue(actualOrganizationName.contains(organizationsName));
			System.out.println("Pass: the Organization has been created");
            
	    	// task of campagain
			home.clickOnCampaignModule();
	    	campaign.clickOnCampaignPlusButton();
	    	
	    	createCampaign.enterCampaignName(campaignName);
	    	createCampaign.clickOnSaveButton();
	    	
	   
			String actualCampaignName=campaignInfo.verifyCampaignInfo(campaignName);
	    	Assert.assertTrue(actualCampaignName.contains(campaignName));
			System.out.println("Pass: the Campaign has been created");
			
			home.clickOnOpportunitiesModule();
			oppertunities.clickOnOpportunitiesPlusButton();
			createOppertunities.enterOppertunitiesName(oppertunitiesName);
			Thread.sleep(2000);
			createOppertunities.clickOrganizationsLookUpButton("Accounts&action",organizationsName);
			Thread.sleep(2000);
			createOppertunities.clickCampaignLookUpButton("Campaigns&action", campaignName);
			Thread.sleep(2000);
			createOppertunities.clickOnSaveButton();
			
			String actualOppertunitiesName = oppertunitiesInfo.verifyOppertunitiesInfo(oppertunitiesName);
			
			Assert.assertTrue(actualOppertunitiesName.contains(oppertunitiesName));
			System.out.println("Pass: the Oppertunities has been created");
			
	}

}
