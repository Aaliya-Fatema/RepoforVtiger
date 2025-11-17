  package products;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.IPathConstant;
import pomRepository.CreatingNewProductPage;
import pomRepository.CreatingNewVendorPage;
import pomRepository.HomePage;
import pomRepository.ProductsPage;
import pomRepository.ProductInformationPage;
import pomRepository.VendorInformationPage;
import pomRepository.VendorsPage;
@Listeners(genericUtility.ListenerImplementationClass.class)
public class CreateProductTest extends BaseClass{
	@Test(retryAnalyzer = genericUtility.RetryImplementationClass.class, priority=2, groups="regression")
	public void createProductAndVerifyProductInformationTest() throws EncryptedDocumentException, IOException, InterruptedException {

		int randomNo=jUtils.generateRandomNo(1000);
		
		String vendorName = eUtils.fetchStringDataFromExcel(IPathConstant.PRODUCT_SHEET_NAME, 17, 2)+randomNo;
		String productName = eUtils.fetchStringDataFromExcel(IPathConstant.PRODUCT_SHEET_NAME, 21, 2);
    	String salesStartDate = eUtils.fetchDateDataFromExcel(IPathConstant.PRODUCT_SHEET_NAME, 22, 2);
     	String salesEndDate = eUtils.fetchDateDataFromExcel(IPathConstant.PRODUCT_SHEET_NAME, 23, 2);
     	
     	
     	System.out.println("=====================================>"+salesEndDate);
     	System.out.println("=====================================>"+salesStartDate);

		HomePage home = new HomePage(driver);
		VendorsPage vendors = new VendorsPage(driver);
		CreatingNewVendorPage createVendors = new CreatingNewVendorPage(driver);
		VendorInformationPage vendorInfo = new VendorInformationPage(driver);
		ProductsPage product = new ProductsPage(driver);
		CreatingNewProductPage createProduct = new CreatingNewProductPage(driver);
		ProductInformationPage productInfo = new ProductInformationPage(driver);
		
		home.clickOnVendorsModule();
		vendors.clickOnVendorsPlusButton();
		
		createVendors.enterVendorName(vendorName);
		createVendors.clickOnSaveButton();
		
		String actualVendorName = vendorInfo.verifyVendorInfo(vendorName);
		
		Assert.assertTrue(actualVendorName.contains(vendorName));
		System.out.println("Pass: the Vendor has been created");
		
		home.clickOnProductsModule();
		
		product.clickOnProductPlusButton();
		
		createProduct.enterProductName(productName);
		
		createProduct.enterSalesStartDate(salesStartDate);
		
		createProduct.enterSalesEndDate(salesEndDate);
		
		Thread.sleep(2000);
		
		createProduct.clickVendorLookUpButton("Vendors&action", vendorName);
		
		createProduct.uploadProductImage(IPathConstant.PRODUCT_IMAGE_FILE_PATH);
		
		createProduct.clickOnSaveButton();
		
		String actualProductName = productInfo.verifyVendorInfo(productName);
		
		Assert.assertTrue(actualProductName.contains(productName));
		System.out.println("Pass: the product has been created");
		
	}



}
