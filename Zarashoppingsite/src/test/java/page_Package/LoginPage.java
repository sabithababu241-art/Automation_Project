package page_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"theme-app\"]/div/div/header/ul[1]/li[1]/a")
	WebElement loginicon;
	@FindBy(xpath="//*[@id=\"zds-:r4:\"]")
	WebElement emailid;
	@FindBy(xpath="//*[@id=\"zds-:r7:\"]")
	WebElement password;
	@FindBy(xpath="//*[@id=\"app\"]/div/main/div[1]/div/div/form/button")
	WebElement loginbtn;
	
		public LoginPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		public void setValues(String email,String pwd) {
			loginicon.click();
			emailid.sendKeys(email);
			password.sendKeys(pwd);
		}
		public void login() {
			loginbtn.click();
		}
}
