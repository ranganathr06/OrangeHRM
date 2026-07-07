package PageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private By username_TF = By.id("username");
	private By password_TF = By.id("password");
	private By submit_btn = By.id("submit");
	private By error_ms = By.id("error");
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
	}
	public void login(String username, String password) {
		driver.findElement(username_TF).sendKeys(username);
		driver.findElement(password_TF).sendKeys(password);
		driver.findElement(submit_btn).click();
	}
	public String getErrorMessage() {
		return driver.findElement(error_ms).getText();
	}
	

}
