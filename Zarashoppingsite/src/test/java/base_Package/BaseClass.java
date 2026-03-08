package base_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class BaseClass {
public	WebDriver driver;	

 @BeforeTest
 public void setUp() 
 {
	 driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.zara.com/in/");	 
 }
}
