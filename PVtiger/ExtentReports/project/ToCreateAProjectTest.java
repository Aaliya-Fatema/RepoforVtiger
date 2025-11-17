package project;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
@Listeners(genericUtility.ListenerImplementationClass.class)
public class ToCreateAProjectTest extends BaseClass { 
		@Test(retryAnalyzer=genericUtility.RetryImplementationClass.class,priority=2, groups="regreesion")
		public void createProjectAndVerifyInformationTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
			int randomNo=jUtils.generateRandomNo(1000);
			String projectName = eUtils.fetchStringDataFromExcel(null, randomNo, randomNo)
		}
		

}
