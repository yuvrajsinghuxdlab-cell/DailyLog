package dailyLog;

import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import baseClass.BaseClass;
import pom_pages.DailylogCreate;
import pom_pages.HomePage;

public class DailyLog extends BaseClass {

	public static void main(String[] args) throws IOException, InterruptedException {

		DailyLog dl = new DailyLog();
		dl.loginSetup();

		// click on user button
		HomePage hp = new HomePage(dl.driver);
		hp.getProject();

		// click daily log project
		DailylogCreate dc = new DailylogCreate(dl.driver);
		dc.getDailyLog();
		
		new Actions(dl.driver).sendKeys(Keys.ESCAPE).build().perform();
		
		
		
		
		
		

		Thread.sleep(6000);
		dl.driver.quit();

	}

}
