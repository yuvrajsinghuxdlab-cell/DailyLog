package baseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import generic_utility.FileUtility;
import pom_pages.LoginPage;

public class BaseClass {
	public WebDriver driver;
	String BROWSER;
	String URL;
	String EMAIL;
	String PASSWORD;

	public void getValueFromFileUtility() throws IOException{

		FileUtility fis = new FileUtility();
		BROWSER = fis.getDataFromPropertiesFile("bro");
		URL = fis.getDataFromPropertiesFile("url");
		EMAIL = fis.getDataFromPropertiesFile("email");
		PASSWORD = fis.getDataFromPropertiesFile("pwd");

	}

	public void launchBrowser() {

		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("invalid browser");
			return;
		}
		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void login() {
		LoginPage lp = new LoginPage(driver);
		 lp.login(EMAIL, PASSWORD);
	}

	public void loginSetup() throws IOException {
		getValueFromFileUtility();
		launchBrowser();
		login();
	}

}
