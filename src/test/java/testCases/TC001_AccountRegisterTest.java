package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegisterPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegisterTest extends BaseClass {

	@Test(groups = { "regression", "master" })
	public void verify_Account_Regs() throws InterruptedException {

		logger.info("*****Starting TC001_AccountRegisterTest*****");

		try {

			HomePage hp = new HomePage(dr);

			hp.clickRegister();
			Thread.sleep(2000);
			logger.info("Clicked on Register Link...");

			AccountRegisterPage accregpage = new AccountRegisterPage(dr);

			logger.info("Providing Customers Details...");
			accregpage.sltGender("male");

			accregpage.setFirstName(randomString());
			accregpage.setLastName(randomString());

			accregpage.setEmail(randomString() + "@lucy.com");

			String password = randomAlphaNumeric();
			accregpage.setPassword(password);
			accregpage.setConfPass(password);

			accregpage.clkregButon();

			Thread.sleep(2000);

			logger.info("Validating Expected Message...");
			String confmsg = accregpage.getmsgConfmsg();
			if (confmsg.equals("Your registration completed")) {

				Assert.assertTrue(true);
			} else {
				logger.error("Test Failed..");
				logger.debug("Debug Logs");
				Assert.assertTrue(false);
			}

			Assert.assertEquals(confmsg, "Your registration completed");

			accregpage.clkContbtn();

		} catch (Exception e) {
			// TODO: handle exception

			Assert.fail();
		}

		logger.info("***** Finish TC001_AccountRegistrationTest *****");

	}

}
