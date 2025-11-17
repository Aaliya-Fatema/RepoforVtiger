package project;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.IPathConstant;
import pomRepository.CreatingNewProjectPage;
import pomRepository.HomePage;
import pomRepository.ProjectInformationPage;
import pomRepository.ProjectPage;

@Listeners(genericUtility.ListenerImplementationClass.class)

public class CreateAProjectTest extends BaseClass {
	@Test(retryAnalyzer = genericUtility.RetryImplementationClass.class, priority = 2, groups = "regression")
	public void creatProjectAndVerifyInformationTest()
			throws EncryptedDocumentException, IOException, InterruptedException {
		int randomNo = jUtils.generateRandomNo(1000);

		String projectName = eUtils.fetchStringDataFromExcel(IPathConstant.PROJECT_SHEET_NAME, 18, 2);

		String projectStartDate = eUtils.fetchDateDataFromExcel(IPathConstant.PROJECT_SHEET_NAME, 19, 2);
		String projectTargetEndDate = eUtils.fetchDateDataFromExcel(IPathConstant.PROJECT_SHEET_NAME, 20, 2);

		System.out.println(projectStartDate);
		System.out.println(projectTargetEndDate);
		
		HomePage home = new HomePage(driver);
		ProjectPage project = new ProjectPage(driver);

		CreatingNewProjectPage createProject = new CreatingNewProjectPage(driver);
		ProjectInformationPage projectInfo = new ProjectInformationPage(driver);
		home.mouseHoverOnMoreDropdown();
		home.clickOnProjectsModule();
		project.ClickOnProjectsPlusButton();
		createProject.enterProjectName(projectName);
		
		createProject.enterProjectsStartDate(projectStartDate);
		createProject.enterProjectTargetEndDate(projectTargetEndDate);

		Thread.sleep(20000);
		createProject.clickOnSaveButton();

		String actualProjectName = projectInfo.verifyProjectInfo(projectName);

		Assert.assertTrue(actualProjectName.contains(projectName));

		System.out.println("Pass: The Project has been created");
	}
}
