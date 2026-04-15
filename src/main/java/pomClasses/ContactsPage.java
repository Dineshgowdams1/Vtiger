package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	
	@FindBy(xpath = "//img[@title='Create Contact...']")
	private WebElement createNewContactIcon;
	
	public ContactsPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	public WebElement getCreateNewContactIcon() {
		return createNewContactIcon;
	}
	
	public void clickOnCreateNewContactIcon() {
		getCreateNewContactIcon().click();
	}
}
