package test_Package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base_Package.BaseClass;
import page_Package.HomePage;
import page_Package.ProductPage;

public class ProductTest extends BaseClass {
	WebDriver driver;
	@Test
	public void searchAddtoCart() {
		HomePage home=new HomePage(driver);
		home.searchProduct("DenimJacket");
		
		ProductPage product=new ProductPage(driver);
		product.selectProduct();		
	}	
}
