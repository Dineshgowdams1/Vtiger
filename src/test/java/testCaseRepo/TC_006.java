package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactPage;
import pomClasses.HomePage;

public class TC_006 extends BaseClass {
	
	@Test (groups = {"System"})
	public void LE_006() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String lname = eutil.getDataFromExcel("Contacts", 7, 1);
		String department = eutil.getDataFromExcel("Contacts", 7, 2); 
		String email = eutil.getDataFromExcel("Contacts", 7, 3);
		String mailing_pin = eutil.getDataFromExcel("Contacts", 7, 4); 
		String mailing_state = eutil.getDataFromExcel("Contacts", 7, 5); 
		String mailing_contry = eutil.getDataFromExcel("Contacts", 7, 6); 
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createNewContact(lname, mailing_state, department, email, mailing_contry, mailing_pin, mailing_pin);
	}

}
	