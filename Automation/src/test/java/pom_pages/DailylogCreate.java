package pom_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DailylogCreate {

	public DailylogCreate(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	// click on daily log
	
	@FindBy(linkText = "Daily Log")
	WebElement dailylog;
	
	
	public void getDailyLog() {
		dailylog.click();
	}
	
	
}
