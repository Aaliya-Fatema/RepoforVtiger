package pomRepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewProjectPage {
	
	public CreatingNewProjectPage(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
		
	}
	
		@FindBy(name="projectname")
		private WebElement projectNameTextField;
		
		@FindBy (name="startdate")
		private WebElement projectStartDate;
		
		@FindBy(name="targetenddate")
		private WebElement projectTargetEndDate;
		
		@FindBy(xpath = "//input[@title=\"Save [Alt+S]\"]") 
		private WebElement saveButton;
		
		public WebElement getProjectNameTextField() {
			return projectNameTextField;
		}
			
		
		public WebElement getProjectStartDate() {
			return  projectStartDate;
		}
		
		public WebElement getProjectTargetEndDate() {
			return projectTargetEndDate;
		}
		public WebElement getSaveButton() {
			return saveButton;
		}
		public void enterProjectName(String projectName) {
			projectNameTextField.sendKeys(projectName);
		}
		public void enterProjectsStartDate(String startDate) throws EncryptedDocumentException, IOException{
			projectStartDate.sendKeys(startDate);
		
		}
		public void enterProjectTargetEndDate(String endDate) throws EncryptedDocumentException, IOException{
			projectTargetEndDate.sendKeys(endDate);
			
		}
		public void clickOnSaveButton() {
			saveButton.click();
		}
}
