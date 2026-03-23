package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	private WebElement email;

	
	@FindBy(id = "password")
	  private WebElement getPwd;

	
	@FindBy(id = "remember-me")
	private WebElement remember;
	
	
	
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;
	
	public void login(String emailValue, String passwordValue) {
		email.sendKeys(emailValue);
		getPwd.sendKeys(passwordValue);
		remember.click();
		loginBtn.click();
	}
	
	
}
