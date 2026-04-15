package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactPage;
import pomClasses.HomePage;

public class TC_005 extends BaseClass {
	
	@Test(groups = {"Smoke"})
	public void LE_005() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String lname = eutil.getDataFromExcel("Contacts", 4, 1);
		String department = eutil.getDataFromExcel("Contacts", 4, 2); 
		String email = eutil.getDataFromExcel("Contacts", 4, 3);
		String mobile = eutil.getDataFromExcel("Contacts", 4, 4); 
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createNewContact(lname, department, email, mobile);
	}
	

}
