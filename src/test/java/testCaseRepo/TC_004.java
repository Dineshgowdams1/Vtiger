package testCaseRepo;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactPage;
import pomClasses.HomePage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

public class TC_004 extends BaseClass {
	
	@Test(groups = {"Smoke","System"})
	public void LE_004() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String fname = eutil.getDataFromExcel("Contacts", 1, 1);
		String lname = eutil.getDataFromExcel("Contacts", 1, 2);
		String title = eutil.getDataFromExcel("Contacts", 1, 3);
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createNewContact(fname, lname, title);
				
	}
	
}
