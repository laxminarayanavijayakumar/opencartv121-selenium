package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

	public WebDriver dr;

	public BasePage(WebDriver dr) {

		this.dr = dr;
		PageFactory.initElements(dr, this);
	}

}
