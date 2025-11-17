package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	
	public ProjectPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
		@FindBy(xpath="//img[@title=\"Create Projects...\"]")		
		private WebElement ProjectsPlusButton;
		
		public WebElement getProjectsPlusButton() {
			 return ProjectsPlusButton;
		}
		
		public void ClickOnProjectsPlusButton() {
			ProjectsPlusButton.click();
		}

}
