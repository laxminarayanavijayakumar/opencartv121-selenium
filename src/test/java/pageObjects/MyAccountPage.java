package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver dr) {

		super(dr);
	}

	@FindBy(xpath = "(//a[@class=\"account\"])[1]")
	WebElement lnkMyAccount;

	@FindBy(xpath = "//a[@class=\"ico-logout\"]")
	WebElement logoutbtn;

	public void setMyAccount() {
		lnkMyAccount.click();
	}

	public void clickLogout() {
		logoutbtn.click();
	}

	public boolean isMyaccount() {

		try {
			return (lnkMyAccount.isDisplayed());
		} catch (Exception e) {
			return false;
		}

	}

}
