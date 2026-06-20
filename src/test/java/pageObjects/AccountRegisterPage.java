package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage {

	public AccountRegisterPage(WebDriver dr) {
		super(dr);
	}

	@FindBy(xpath = "//input[@id=\"gender-male\"]")
	WebElement male;

	@FindBy(xpath = "//input[@id=\"gender-female\"]")
	WebElement female;

	@FindBy(xpath = "//input[@name=\"FirstName\"]")
	WebElement txt_firstname;

	@FindBy(xpath = "//input[@name=\"LastName\"]")
	WebElement txt_lastname;

	@FindBy(xpath = "//input[@id=\"Email\"]")
	WebElement txt_email;

	@FindBy(xpath = "//input[@id=\"Password\"]")
	WebElement txt_password;

	@FindBy(xpath = "//input[@name=\"ConfirmPassword\"]")
	WebElement txt_confpass;

	@FindBy(xpath = "//input[@name=\"register-button\"]")
	WebElement clk_regbuton;

	@FindBy(xpath = "//div[@class=\"result\"]")
	WebElement msg_conform;

	@FindBy(xpath = "//input[@value=\"Continue\"]")
	WebElement clk_contbtn;

	public void sltGender(String gender) {
		if (gender.equalsIgnoreCase("male")) {
			male.click();
		} else if (gender.equalsIgnoreCase("female")) {
			female.click();
		} else {
			System.out.println("error in selection..");
		}
	}

	public void setFirstName(String fname) {
		txt_firstname.sendKeys(fname);
	}

	public void setLastName(String lName) {
		txt_lastname.sendKeys(lName);
	}

	public void setEmail(String email) {
		txt_email.sendKeys(email);
	}

	public void setPassword(String pasword) {
		txt_password.sendKeys(pasword);
	}

	public void setConfPass(String confPass) {
		txt_confpass.sendKeys(confPass);
	}

	public void clkregButon() {
		clk_regbuton.click();
	}

	public String getmsgConfmsg() {
		try {
			return (msg_conform.getText());
		} catch (Exception e) {
			// TODO: handle exception
			return (e.getMessage());
		}
	}

	public void clkContbtn() {
		clk_contbtn.click();
	}

}
