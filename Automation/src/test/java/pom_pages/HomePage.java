package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button//span[text()='Users']")
	WebElement userBtn;

	@FindBy(linkText = "Projects")
	WebElement project;

	@FindBy(xpath = "//div[text()='5005 Williams Rdd']")
	WebElement projectName;

	@FindBy(xpath = "//div//span[text()='Tools']")
	WebElement tools;

	public void getProject() {
		userBtn.click();
		project.click();
		projectName.click();
		tools.click();
	}

}
