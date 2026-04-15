package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

/**
 * This is an utility class which stores the functionality from selenium 
 * @author dinesh
 * @version 2026-03-26
 */
public class SeleniumUtility {
	
	/**
	 * This is a generic method to access the web application
	 * @param driver
	 * @param URL
	 */
	public void accessApplication(WebDriver driver, String URL) {
		driver.get(URL);
	}
	
	/**
	 * This is a generic method to maximize the window
	 * @param driver
	 */
	public void maximimizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * This is a generic method to give implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
		
	}
	
	/**
	 * This is a to wait for element explicitly generic method 
	 * @param driver
	 * @param maxTime
	 * @param by
	 */
	public void waitForElementToBeVisible(WebDriver driver, int maxTime, By by) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTime));
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	
	/**
	 * This is a generic method to refresh the current webpage
	 * @param driver
	 */
	public void refreshwebpage(WebDriver driver) {
		driver.navigate().refresh();
	}

////////****************** Mouse Actions ************************//////////////////////	
	
	/**
	 * This is a generic methods to scroll the webpage
	 * @param driver
	 * @param element
	 */
	public void scrollingOperation(WebDriver driver, WebElement element) {
		Actions act  = new Actions(driver);
		act.scrollToElement(element).perform();
	}
	
	/**
	 * This is a generic method to perform mouse hovering action
	 * @param driver
	 * @param element
	 */
	public void mouseHovering(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	/**
	 * This is a generic method to perform double click operation on a Webelement 
	 * @param driver
	 * @param element
	 */
	public void doubleClick(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}
	
	/////////////////////************ Dropdowns ***************//////////////////
	
	/**
	 * This is a generi method to select an option in dropdown using value attribute
	 * @param dropdownEle
	 * @param value
	 */
	public void selectOptionByValue(WebElement dropdownEle, String value) {
		Select sel = new Select(dropdownEle);
		sel.selectByValue(value);
	}
	
	/**
	 * this is a generic method to select an option in dropdown using visible text
	 * @param dropdownEle
	 * @param visibleText
	 */
	public void selectOptinByVisibleText(WebElement dropdownEle, String visibleText) {
		Select sel = new Select(dropdownEle);
		sel.deselectByVisibleText(visibleText);
	}
	
	/**
	 * This is a generic method to select an option in dropdown using index
	 * @param dropdownEle
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdownEle, int index) {
		Select sel = new Select(dropdownEle);
		sel.selectByIndex(index);
	}
	
	/**
	 * This is a generic mentod to switch the control inside a frame
	 * @param driver
	 * @param frameIndex
	 */
	public void switchToFrameUsingIndex(WebDriver driver, int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}
	
	/**
	 * This is a generic method to switch the control inside a frame 
	 * @param driver
	 * @param nameOrId
	 */
	public void switchToFrameUsingNameOrId(WebDriver driver, String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	
	/**
	 * This is a generic method to switch the control inside a frame
	 * @param driver
	 * @param frameEle
	 */
	public void switchToFrameUsingEle(WebDriver driver, WebElement frameEle) {
		driver.switchTo().frame(frameEle);
	}
	
	/////////////////////*******  Alert *****///////////////
	
	/**
	 * This is a generic method to accept the alert popup
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	/**
	 * This is a generic method to dismiss the alert popup
	 * @param driver
	 */
	public void dismissAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	//////////////////////************ Multiple Windows **********//////////////////////
	
	/**
	 * This is a generic method to switch the control to 2nd tab
	 * @param driver
	 */  
	public void switchToSecondTab(WebDriver driver) {
		String pid = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(allIds)) {
				driver.switchTo().window(id);
			}
		}
	}
	
	///////////****** File Upload a file *****////////////
	
	/**
	 * This is a generic method to Upload a file
	 * @param fileUploadEle
	 * @param filePath
	 */
	public void uploadFile(WebElement fileUploadEle, String filePath) {
		fileUploadEle.sendKeys(filePath);
	}
	
	///////////////////***********   Screenshot   *************/////////////////////
	
	/**
	 * This is a generic method to capture web page screenshot
	 * @param driver
	 * @param screenshotName
	 * @return
	 * @throws IOException
	 */
	public String webpageScreenshot(WebDriver driver, String screenshotName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshot\\"+screenshotName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();          // Used for Listeners
		
	}
}
