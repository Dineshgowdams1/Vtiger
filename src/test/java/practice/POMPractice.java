package practice;



import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.IPathutility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;
import pomClasses.LoginPage;

public class POMPractice {
	
	@FindBy(name = "user_name")
	WebElement usernameTF;
	
	public POMPractice(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		PropertiesUtility putil = new PropertiesUtility();
		String url = putil.getDataFromProperties("url");
		String un = putil.getDataFromProperties("username");
		String pwd = putil.getDataFromProperties("password");
		SeleniumUtility sutil = new SeleniumUtility();
		WebDriver driver = new ChromeDriver();
		sutil.accessApplication(driver,url);
		sutil.maximimizeWindow(driver);
		sutil.implicitWait(driver, 15);
	//	WebElement uernameTF = driver.findElement(By.name("user_name"));
//		POMPractice p = new POMPractice(driver);
//		p.usernameTF.sendKeys(un);
//		Thread.sleep(2000);
//		sutil.refreshwebpage(driver);
//		Thread.sleep(2000);
//		p.usernameTF.sendKeys(un); 

		LoginPage ln = new LoginPage(driver);
		ln.loginToApplication(un, pwd);
				
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMeanu();
				
		LeadsPage lep = new LeadsPage(driver);
//		lep.getCreateNewLeadIcon().click();
		lep.clickOnCreateNewLeadsIcon();
		
		ExcelUtility eutil = new ExcelUtility();
		String fname = eutil.getDataFromExcel("Leads", 1, 1);
		String lname = eutil.getDataFromExcel("Leads", 1, 2);
		String company = eutil.getDataFromExcel("Leads", 1, 3);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLead(fname, lname, company);
		hp.clickOnSignoutIcon(driver);
		driver.quit();
	}

}
