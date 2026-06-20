package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver dr) {

		super(dr);
	}

	@FindBy(xpath = "//input[@name=\"Email\"]")
	WebElement txtuseremail;

	@FindBy(xpath = "//input[@name=\"Password\"]")
	WebElement txtuserpasswod;

	@FindBy(xpath = "//input[@value=\"Log in\"]")
	WebElement loginbtn;

	public void setEmail(String email) {
		txtuseremail.sendKeys(email);
	}

	public void setPassword(String password) {
		txtuserpasswod.sendKeys(password);
	}

	public void clickLogin() {
		loginbtn.click();
	}

}
