package pomRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProjectInformationPage {
	WebDriver driver;
	public ProjectInformationPage(WebDriver driver) {
		
		this.driver= driver;
	}
	 public String verifyProjectInfo(String projectName) {
		 
		 return driver.findElement(By.xpath("//span[contains(text(),'"+projectName+"')]")).getText();
		 
	 }

}
