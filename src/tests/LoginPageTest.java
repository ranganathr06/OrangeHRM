package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Generic.BasePage;

public class LoginPageTest extends BasePage{
	@Test
	public void positivelogin() {
		lp.login("student", "Password123");
		Assert.assertEquals(driver.getCurrentUrl(), "https://practicetestautomation.com/logged-in-successfully/" );
		Assert.assertEquals(home.getSuccessMsg(),"Logged In Successfully");
		Assert.assertTrue(home.checkLogoutDisplayed());
	}
	@Test (priority=2)
	public void negativeUserTest () {
		lp.login("wrong", "Password123");
		Assert.assertEquals(lp.getErrorMessage(), "Your username is invalid!");
	}
	@Test  (priority=3)
	public void negativePasswordTest() {
		lp.login("student", "5ttassword123");
		Assert.assertEquals(lp.getErrorMessage(), "Your password is invalid!");
	}
}