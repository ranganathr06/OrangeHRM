package PageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	private By successMsg = By.xpath("//h1[@class= 'post-title']");
	private By logout_btn = By.xpath("//a[.='Log out']");
	private WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	public String getSuccessMsg() {
		return driver.findElement(successMsg).getText();
	}
	public boolean checkLogoutDisplayed() {
		// TODO Auto-generated method stub
		return driver.findElement(logout_btn).isDisplayed();	
		}

}
