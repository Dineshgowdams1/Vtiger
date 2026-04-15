package practice;

//import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
//import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {

//		FileInputStream fis = new FileInputStream("C:\\Users\\admin\\OneDrive\\Desktop\\TestData.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		String Url = prop.getProperty("url");
//		String un = prop.getProperty("Username");
//		String pwd = prop.getProperty("Password");
		PropertiesUtility putil = new PropertiesUtility();
		String Url = putil.getDataFromProperties("url");
		String un = putil.getDataFromProperties("username");
		String pwd = putil.getDataFromProperties("password");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(Url);
		driver.findElement(By.name("username")).sendKeys(un,Keys.TAB,pwd,Keys.ENTER);	
	}

}
