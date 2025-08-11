package commonFunctions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class CustomerPage {
	
	WebDriver driver;
	public CustomerPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//define Or for Supplier Module
	@FindBy(xpath = "(//a[starts-with(text(),'Customers')])[2]")
	WebElement Customer_Link;
	
	@FindBy(xpath = "(//span[contains(@data-caption,'Add')])[1]")
	WebElement Add_ClickIcon;
	
	@FindBy(xpath = "//input[@id='x_Customer_Number']")
	WebElement Customer_Number;
	
	@FindBy(xpath = "//input[@id='x_Customer_Name']")
	WebElement Customer_Name;
	
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement Customer_Address;
	
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement Customer_City;
	
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement Customer_Country;
	
	@FindBy(xpath = "//input[@id='x_Contact_Person']")
	WebElement Customer_ContactPerson;
	
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Customer_Pnumber;
	
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement Customer_Email;
	
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement Customer_Mnumber;
	
	@FindBy(xpath = "//input[@id='x_Notes']")
	WebElement Customer_Notes;
	
	@FindBy(xpath = "//button[@id='btnAction']")
	WebElement click_btn;
	
	@FindBy(xpath = "//button[starts-with(text(),'OK!')]")
	WebElement click_confirmOK;
	
	@FindBy(xpath = "(//button[starts-with(text(),'OK')])[6]")
	WebElement click_AlertOK;
	
	@FindBy(xpath = "(//span[contains(@data-caption,'Search')])[1]")
	WebElement click_SearchPanel;
	
	@FindBy(xpath = "//input[@id='psearch']")
	WebElement search_TextBox;
	
	@FindBy(xpath = "(//button[starts-with(text(),'Search')])[1]")
	WebElement search_Button;
	
	//table operation
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr/td[5]/div/span/span")
	WebElement webtable;	
	
	//methods for add Customer
	public boolean add_Customer(String cname,String Address,String city,String country,String cperson,
			String pnumber,String email,String mnumber,String notes) throws Throwable {
		Actions ac= new Actions(driver);
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		ac.moveToElement(Customer_Link).click().perform();
		
		
		//wait until add + icon is clickable 
		mywait.until(ExpectedConditions.elementToBeClickable(Add_ClickIcon));
		ac.moveToElement(Add_ClickIcon).click().perform();
		
		//wait until Customer number textbox visible
		mywait.until(ExpectedConditions.visibilityOf(Customer_Number));
		
		//capturing Customer number into one variable
		String exp_data = Customer_Number.getAttribute("value");
		this.Customer_Name.sendKeys(cname);
		this.Customer_Address.sendKeys(Address);
		this.Customer_City.sendKeys(city);
		this.Customer_Country.sendKeys(country);
		this.Customer_ContactPerson.sendKeys(cperson);
		this.Customer_Pnumber.sendKeys(pnumber);
		this.Customer_Email.sendKeys(email);
		this.Customer_Mnumber.sendKeys(mnumber);
		this.Customer_Notes.sendKeys(notes);
		this.click_btn.sendKeys(Keys.ENTER);
		
		//wait until confirm ok is clickable
		mywait.until(ExpectedConditions.elementToBeClickable(click_confirmOK));
		this.click_confirmOK.click();
		
		//wait until ok alert is clickable
		mywait.until(ExpectedConditions.elementToBeClickable(click_AlertOK));
		this.click_AlertOK.click();
		
		mywait.until(ExpectedConditions.visibilityOf(click_SearchPanel));
		if(!search_TextBox.isDisplayed()) {
			//click on search panel when search textbox is not displayed
			this.click_SearchPanel.click();
		}
		Thread.sleep(2000);
		this.search_TextBox.clear();
		this.search_TextBox.sendKeys(exp_data);
		this.search_Button.click();
		Thread.sleep(2000);
		
		//capturing the Customer number cell data
		String Act_data = webtable.getText();
		Reporter.log(exp_data+" --- "+Act_data);
		
		if(Act_data.equals(exp_data)) {
			return true;
		}else {
			return false;
		}	
	}
}
