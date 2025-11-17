package organization;


import java.io.IOException;
import java.sql.SQLException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.IPathConstant;
import pomRepository.CreatingNewOrganizationsPage;
import pomRepository.HomePage;
import pomRepository.OrganizationsInformationPage;
import pomRepository.OrganizationsPage;
/**  
* 
* @author Aaliya
*
*/
@Listeners(genericUtility.ListenerImplementationClass.class)
public class ToCreateAnOrganizationsTest extends BaseClass {
	
	@Test(retryAnalyzer = genericUtility.RetryImplementationClass.class, priority=1, groups="regression")
	public void toCreateAOrganisationAndVerifyTheOrganisationDetails() throws EncryptedDocumentException, IOException, SQLException {
		//Test Data
		int randomNo=jUtils.generateRandomNo(100);
		
		String organizationsName = eUtils.fetchStringDataFromExcel(IPathConstant.ORGANIZATIONS_SHEET_NAME, 17, 2);
		

		//Creating objects of all POM classes required
		HomePage home = new HomePage(driver);
		OrganizationsPage organization = new OrganizationsPage(driver);
		CreatingNewOrganizationsPage createOrganization= new CreatingNewOrganizationsPage(driver);
		OrganizationsInformationPage organizationInfo = new OrganizationsInformationPage(driver);

		home.clickOnOrganizationsModule();
		//Assert.fail();
		organization.clickOnOrganizationsPlusButton();
		//Assert.fail();
		createOrganization.enterOrganizationsName(organizationsName);
		
		createOrganization.clickOnSaveButton();
		
		String actualorganizationsInfo = organizationInfo.verifyOrganizationsInfo(organizationsName);
		
		Assert.assertTrue(actualorganizationsInfo.contains(organizationsName));
		System.out.println("Pass: the Organization has been generated");
		
		//String dataFromDataBase = dbUtils.fetchDataFromDataBase(connection, "select * from lead;", 1);
		
		//System.out.println(dataFromDataBase);
				
			
						
			
			
		
	}

}

