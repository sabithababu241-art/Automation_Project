package page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"main\"]/div/div/div/section/div/section[1]/ul/li[3]/div[1]/a/div/div/div/div/div[2]/ul/li[1]/div/div/img")
	WebElement Selectprdt;
	@FindBy(xpath="//*[@id=\"main\"]/div/div[1]/div[1]/div[2]/div/div[2]/div/div/button")
	WebElement Addcart;
	@FindBy(xpath="//*[@id=\"main\"]/div/div[1]/div[1]/div[2]/div/div[2]/div/div[2]/ul/li[3]/button")
	WebElement Selectsize;
	
		public ProductPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		public void selectProduct() {
			Selectprdt.click();
			Addcart.click();
			Selectsize.click();
		}
}
