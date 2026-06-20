package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups = { "sanity", "master" })
	public void verify_Login() {

		logger.info("***** Starting TC002_LoginTest *****");
		try {
			HomePage hp = new HomePage(dr);

			logger.info("***** Going To Login Page *****");
			hp.clickLogin();

			LoginPage lp = new LoginPage(dr);

			logger.info("***** Logging In Using User Credentials *****");
			lp.setEmail(propts.getProperty("email"));
			lp.setPassword(propts.getProperty("password"));
			lp.clickLogin();

			MyAccountPage maccpage = new MyAccountPage(dr);

			logger.info("***** Chicking Curect User Email *****");
			boolean myaccount = maccpage.isMyaccount();

			Assert.assertEquals(myaccount, true, "Login Failed");

			Assert.assertTrue(myaccount);

			maccpage.clickLogout();
		} catch (Exception e) {
			Assert.fail();
		}

		logger.info("***** Ending TC002_LoginTest *****");

	}

}
