package Generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import PageLayer.HomePage;
import PageLayer.LoginPage;

public class BasePage {
	public WebDriver driver;
	public LoginPage lp;
	public HomePage home;
	
	@BeforeMethod
	public void setup() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(ReadProperty.getProperty("testurl"));
		lp = new LoginPage(driver);
		home = new HomePage(driver);
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	

}
