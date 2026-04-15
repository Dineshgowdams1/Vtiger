package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//Declaring the WebElement
	
	@FindBy(name = "user_name")
	private WebElement usernameTextField;
	
	@FindBy(name = "user_password")
	private WebElement passwordTextField;
	
	@FindBy(id = "submitButton")
	private WebElement loginButton;
	
	// Initializing the WebElement 
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	// public getter
	
	public WebElement getUserPasswordTextField() {
		return passwordTextField;
	}
	
	public WebElement getUserNameTextField() {
		return usernameTextField;
	}
	
	public WebElement getLoginButton() {
		return loginButton;	
	}
	
	// Utilizing the WebElements
	
	/**
	 * This is a business library to login to the web application 
	 * @param UN
	 * @param PWD
	 */
	
	public void loginToApplication(String UN, String PWD) {
		getUserNameTextField().sendKeys(UN);
		getUserPasswordTextField().sendKeys(PWD);
		getLoginButton().click();
	}
	
}
