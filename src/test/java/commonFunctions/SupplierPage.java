package commonFunctions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class SupplierPage {
	
	WebDriver driver;
	public SupplierPage(WebDriver driver) {
		this.driver=driver;
	}
	
	//define Or for Supplier Module
	@FindBy(xpath = "(//a[starts-with(text(),'Suppliers')])[2]")
	WebElement Supplier_Link;
	
	@FindBy(xpath = "(//span[contains(@data-caption,'Add')])[1]")
	WebElement Add_ClickIcon;
	
	@FindBy(xpath = "//input[@id='x_Supplier_Number']")
	WebElement Supplier_Number;
	
	@FindBy(xpath = "//input[@id='x_Supplier_Name']")
	WebElement Supplier_Name;
	
	@FindBy(xpath = "//textarea[@id='x_Address']")
	WebElement Supplier_Address;
	
	@FindBy(xpath = "//input[@id='x_City']")
	WebElement Supplier_City;
	
	@FindBy(xpath = "//input[@id='x_Country']")
	WebElement Supplier_Country;
	
	@FindBy(xpath = "//input[@id='x_Contact_Person']")
	WebElement Supplier_ContactPerson;
	
	@FindBy(xpath = "//input[@id='x_Phone_Number']")
	WebElement Supplier_Pnumber;
	
	@FindBy(xpath = "//input[@id='x__Email']")
	WebElement Supplier_Email;
	
	@FindBy(xpath = "//input[@id='x_Mobile_Number']")
	WebElement Supplier_Mnumber;
	
	@FindBy(xpath = "//textarea[@id='x_Notes']")
	WebElement Supplier_Notes;
	
	@FindBy(xpath = "//button[@id='btnAction']")
	WebElement click_btn;
	
	@FindBy(xpath = "//button[starts-with(text(),'OK!')]")
	WebElement click_confirmOK;
	
	@FindBy(xpath = "(//button[starts-with(text(),'OK')])[6]")
	WebElement click_AlertOK;
	
	@FindBy(xpath = "(//span[contains(@data-caption,'Search')])[1]")
	WebElement click_SearchPanel;
	
	@FindBy(xpath = "(//input[contains(@name,'psearch')])[1]")
	WebElement search_TextBox;
	
	@FindBy(xpath = "(//button[starts-with(text(),'Search')])[1]")
	WebElement search_Button;
	
	//table operation
	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr/td[6]/div/span/span")
	WebElement webtable;	
	
	//methods for add suppliers
	public boolean add_supplier(String sname,String Address,String city,String country,String cperson,String pnumber,String email,String mnumber,String notes) throws Throwable {
		Actions ac= new Actions(driver);
		ac.moveToElement(Supplier_Link).click().perform();
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		//wait until add + icon is clickable 
		mywait.until(ExpectedConditions.elementToBeClickable(Add_ClickIcon));
		ac.moveToElement(Add_ClickIcon).click().perform();
		
		//wait until supplier number textbox visible
		mywait.until(ExpectedConditions.visibilityOf(Supplier_Number));
		
		//capturing supplier number into one variable
		String exp_data = Supplier_Number.getAttribute("value");
		this.Supplier_Name.sendKeys(sname);
		this.Supplier_Address.sendKeys(Address);
		this.Supplier_City.sendKeys(city);
		this.Supplier_Country.sendKeys(country);
		this.Supplier_ContactPerson.sendKeys(cperson);
		this.Supplier_Pnumber.sendKeys(pnumber);
		this.Supplier_Email.sendKeys(email);
		this.Supplier_Mnumber.sendKeys(mnumber);
		this.Supplier_Notes.sendKeys(notes);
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
		
		//capturing the suppliernumber cell data
		String Act_data = webtable.getText();
		Reporter.log(exp_data+" --- "+Act_data);
		
		if(Act_data.equals(exp_data)) {
			return true;
		}else {
			return false;
		}	
	}
	
}
