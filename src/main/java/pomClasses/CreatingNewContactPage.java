package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {

	@FindBy(name = "firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name = "lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name = "title")
	private WebElement titleTextFiled;
	
	@FindBy(name = "department")
	private WebElement departmentTextField;
	
	@FindBy(name = "email")
	private WebElement emailTextField;
	
	@FindBy(name = "mobile")
	private WebElement mobileTextField;
	
	@FindBy(name = "mailingcity")
	private WebElement mailingcityTextField;
	
	@FindBy(name = "mailingstate")
	private WebElement mailingStateTextField;
	
	@FindBy(name = "mailingcountry")
	private WebElement mailingCountryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getTitleTextFiled() {
		return titleTextFiled;
	}

	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingcityTextField() {
		return mailingcityTextField;
	}

	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}

	public WebElement getMailingCountryTextField() {
		return mailingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * This is a business library to create a new contact
	 * @param fname
	 * @param lname
	 * @param title
	 */
	public void createNewContact(String fname, String lname, String title) {
		getFirstNameTextField().sendKeys(fname);
		getLastNameTextField().sendKeys(lname);
		getTitleTextFiled().sendKeys(title);
		getSaveButton().click();
	}
	/*
	 * This is a business library to create a new contact
	 * @param lname
	 * @param department
	 * @param email
	 * @param mobile
	 */
	public void createNewContact(String lname,String department, String email, String mobile) {
		getLastNameTextField().sendKeys(lname);
		getDepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create a new contact
	 * @param lname
	 * @param title
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param mailingContry
	 */
	public void createNewContact(String lname, String title,String department, String email,String mailingCity, String mailingState, String mailingContry) {
		getLastNameTextField().sendKeys(lname);
		getEmailTextField().sendKeys(title);
		getDepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		getMailingcityTextField().sendKeys(mailingCity);
		getMailingStateTextField().sendKeys(mailingState);
		getMailingCountryTextField().sendKeys(mailingContry);
		getSaveButton().click();
	}
	
}

	