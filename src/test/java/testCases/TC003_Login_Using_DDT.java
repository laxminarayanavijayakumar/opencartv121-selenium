package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_Login_Using_DDT extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = {"Datadriven"}) // getting data provider from different class:-
	public void verify_login_usring_ddt(String useremail, String password, String exp) {

		logger.info("***** Starting TC003_LoginTest *****");

		try {
			HomePage hp = new HomePage(dr);

			logger.info("***** Going To Login Page *****");
			hp.clickLogin();

			LoginPage lp = new LoginPage(dr);

			logger.info("***** Logging In using User Credentials *****");
			lp.setEmail(useremail);
			lp.setPassword(password);
			lp.clickLogin();

			MyAccountPage map = new MyAccountPage(dr);
			logger.info("***** Chicking Current UserEmail And Password Valide Or Invalide *****");
			boolean myaccount = map.isMyaccount();

			if (exp.equalsIgnoreCase("Valid")) {
				if (myaccount == true) {
					Assert.assertTrue(true);
					map.clickLogout();
				} else {
					Assert.assertTrue(false);
				}
			} else if (exp.equalsIgnoreCase("Invalid")) {
				if (myaccount == true) {
					Assert.assertTrue(false);
					map.clickLogout();
				} else {
					Assert.assertTrue(true);
				}
			}
		} catch (Exception e) {
			Assert.fail();
		}

		logger.info("***** Ending TC003_LoginTest *****");
	}

}
