package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver dr) {
		super(dr);
	}

//	By txt_username_loc = By.xpath("//input[@name=\"username\"]");

	@FindBy(xpath = "//a[@class=\"account\"]")
	WebElement lnkMyaccount;

	@FindBy(xpath = "//a[@class=\"ico-register\"]")
	WebElement lnkRegister;

	@FindBy(xpath = "//a[@class=\"ico-login\"]")
	WebElement lnklogin;

	public void clickMyAccount() {
		lnkMyaccount.click();
	}

	public void clickRegister() {
		lnkRegister.click();
	}

	public void clickLogin() {
		lnklogin.click();
	}

}
