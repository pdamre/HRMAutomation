package testClassesExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import base.LoginPage;

public class LogInTest extends BaseClass {

	@Test
	public void verifyLogin ()  {

		LoginPage login = new LoginPage(driver);
		login.hRMLogIn(rec.getUsername(), rec.getPassword());
        Assert.assertTrue(login.confirmUser(),"LoginFailed");
	}
	
}
