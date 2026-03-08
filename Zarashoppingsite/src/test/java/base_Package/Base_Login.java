package base_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Base_Login {
public WebDriver driver;

@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://account.zara.com/login/password?store_id=11744&store_code=in&language_code=en&language=en-GB");
}
}
