package test_Package;

import org.testng.annotations.Test;

import base_Package.Base_Login;
import page_Package.LoginPage;
import utilities_Package.UtilLogin;

@Test
public class LoginTest extends Base_Login {
	public void verifyLogin() {
		String xlPath="C:\\Users\\HP\\OneDrive\\Documents\\Book1.xlsx";
		String sheetName="Sheet1";
		int rowCount=UtilLogin.getRowCount(xlPath, sheetName);
	
		for(int i=1;i<=rowCount;i++) {
			LoginPage page=new LoginPage(driver);
			String username=UtilLogin.getCellValue(xlPath, sheetName, i, 0);
			System.out.println("username  "+username);
			String password=UtilLogin.getCellValue(xlPath, sheetName, i, 1);
			System.out.println("password  "+password);
			page.setValues(username, password);
			page.login();
			
			String expurl="https://account.zara.com/login/password?store_id=11744&store_code=in&language_code=en&language=en-GB";
			String acturl= driver.getCurrentUrl();
			
			if(acturl.equals(expurl)) {
				System.out.println("Pass");
			}
			else
			{
				System.out.println("Fail");
			}
		}
}
	}

