package driverFatory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.CustomerPage;
import commonFunctions.SupplierPage;
import utill.AppUtils;
import utill.ExcelFileUtil;

public class AppTest extends AppUtils {
	
	String fileInputpath ="./DataTables/ERPData.xlsx";
	String fileoutputpath ="./DataTables/SupplierModule.xlsx";
	String fileoutputpath1 ="./DataTables/customerModule.xlsx";
	ExtentReports reports;
	ExtentTest logger;
	
	@Test(enabled = true,priority = 0)
	public void verifySupplier() throws Throwable {
		reports = new ExtentReports("./target/ERP/supplier.html");
		logger = reports.startTest("supplier");
		
		//creating object for excelfileutil class 
		ExcelFileUtil xl= new ExcelFileUtil(fileInputpath);
		int rc= xl.RowCount("supplierdata");
		Reporter.log("no of row count" +rc,true);
		logger.log(LogStatus.INFO, "no of row count "+rc);
		
		for(int i=1;i<=rc;i++) {
			String sname=xl.getcellData("supplierdata", i, 0);
			String address=xl.getcellData("supplierdata", i, 1);
			String city=xl.getcellData("supplierdata", i, 2);
			String country=xl.getcellData("supplierdata", i, 3);
			String cperson=xl.getcellData("supplierdata", i, 4);
			String pnumber=xl.getcellData("supplierdata", i, 5);
			String email=xl.getcellData("supplierdata", i, 6);
			String mnumber=xl.getcellData("supplierdata", i, 7);
			String notes=xl.getcellData("supplierdata", i, 8);
			
			SupplierPage sup=PageFactory.initElements(driver, SupplierPage.class);
			boolean res = sup.add_supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
			logger.log(LogStatus.INFO, sname+" "+address+" "+city+" "+country+" "+cperson+" "+pnumber+" "+email+" "+mnumber+" "+notes);
			if(res) {
				xl.setCellData("supplierdata", i, 9, "pass", fileoutputpath);
				logger.log(LogStatus.PASS, "Add supplier success");
			}else {
				xl.setCellData("supplierdata", i, 9, "fail", fileoutputpath);
				logger.log(LogStatus.FAIL, "Add supplier unsuccess");
			}
			reports.endTest(logger);
			reports.flush();
			
		}
	}
	
	@Test(enabled = true,priority = 1)
	public void validateCustomer() throws Throwable {
		
		reports = new ExtentReports("./target/ERP/customer.html");
		logger = reports.startTest("Customer");
		
		ExcelFileUtil xl=new ExcelFileUtil(fileInputpath);
		int rc= xl.RowCount("customerdata");
		Reporter.log("no of rows in customer sheet"+rc,true);
		logger.log(LogStatus.INFO, "no of row count "+rc);
		
		
		for(int i=1;i<=rc;i++) {
			
			logger = reports.startTest("validate customer");
			String cname = xl.getcellData("customerdata", i, 0);
			String Address = xl.getcellData("customerdata", i, 1);
			String city = xl.getcellData("customerdata", i, 2);
			String country = xl.getcellData("customerdata", i, 3);
			String cperson = xl.getcellData("customerdata", i, 4);
			String pnumber = xl.getcellData("customerdata", i, 5);
			String email = xl.getcellData("customerdata", i, 6);
			String mnumber = xl.getcellData("customerdata", i, 7);
			String notes = xl.getcellData("customerdata", i, 8);
			
			logger.log(LogStatus.INFO, cname+" "+Address+" "+city+" "+country+" "+cperson+" "+pnumber+" "+email+" "+mnumber+" "+notes);
			CustomerPage cus= PageFactory.initElements(driver, CustomerPage.class);
			boolean res= cus.add_Customer(cname, Address , city, country, cperson, pnumber, email, mnumber, notes);
			if(res) {
				xl.setCellData("customerdata", i, 9, "pass", fileoutputpath1);
				logger.log(LogStatus.PASS, "Add Customer success");
			}else {
				xl.setCellData("customerdata", i, 9, "fail", fileoutputpath1);
				logger.log(LogStatus.FAIL, "Add Customer unsuccess");
			}
			reports.endTest(logger);
			reports.flush();
		}
		
	}
}
