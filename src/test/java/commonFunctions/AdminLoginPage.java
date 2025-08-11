package commonFunctions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLoginPage {
	
	WebDriver driver;
	
	//constructor for invoking webdriver methods
	public AdminLoginPage(WebDriver dr) {
		this.driver=dr;
	}
	
	//define Or for admin login
	@FindBy(xpath = "//input[@id='username']")
	WebElement ObjUser;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement ObjPass;
	
	@FindBy(xpath = "//button[@id='btnsubmit']")
	WebElement ObjLogin;
	
	
	//method for login 
	public void adminLogin(String user,String pass) {
		ObjUser.clear();
		ObjUser.sendKeys(user);
		ObjPass.clear();
		ObjPass.sendKeys(pass);
		ObjLogin.click();
	}
}
