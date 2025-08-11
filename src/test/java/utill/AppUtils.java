package utill;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import commonFunctions.AdminLoginPage;
import commonFunctions.AdminLogoutPage;

public class AppUtils {
	
	public static WebDriver driver;
	public static Properties conpro;
	
	@BeforeMethod
	public static void setUp() throws Throwable {
		
		conpro = new Properties();
		
		//load property file here
		conpro.load(new FileInputStream("./PropertyFiles/Environment.properties"));
		if(conpro.getProperty("Browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			AdminLoginPage login=PageFactory.initElements(driver, AdminLoginPage.class);
			login.adminLogin("admin", "master");			
		}
		else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			AdminLoginPage login=PageFactory.initElements(driver, AdminLoginPage.class);
			login.adminLogin("admin", "master");
		}
		else {
			try {
				
				throw new IllegalArgumentException("browser value is not matching");
				
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	
	@AfterMethod
	public static void tearDown() {
		AdminLogoutPage logout= PageFactory.initElements(driver, AdminLogoutPage.class);
		logout.adminlogout();
		driver.quit();
	}

}
