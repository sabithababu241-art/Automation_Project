package page_Package;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait;
	@FindBy(xpath="//*[@id=\"I2024-HOME\"]/body")
	WebElement closebtn;
	@FindBy(xpath="//*[@id=\"theme-app\"]/div/div/header/ul/li[1]/a/span/span")
	WebElement Searchicon;
	@FindBy(xpath="//*[@id=\"search-home-form-combo-input\"]")
	WebElement SearchPrdt;

		public HomePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
			wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		}
		public void searchProduct(String productName) {
			Searchicon.click();
			SearchPrdt.click();
			SearchPrdt.sendKeys(productName);
			SearchPrdt.sendKeys(Keys.ENTER);
		}	
}
