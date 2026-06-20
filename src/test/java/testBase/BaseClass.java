package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver dr;
	public Logger logger;
	public Properties propts;

	@BeforeClass(groups = { "sanity", "regression", "master", "Datadriven" })
	@Parameters({ "OS", "browser" }) // @Optional("Windows") String ossys, @Optional("chrome") String brname) use in
										// latest maven-surefire-plugin:-
	public void setup(String ossys, String brname) throws IOException {

//		Loading config.properties file:-
		FileReader file = new FileReader("./src/test/resources/config.properties");
		propts = new Properties();
		propts.load(file);

		logger = (Logger) LogManager.getLogger(this.getClass());

		if (propts.getProperty("execution_env").equalsIgnoreCase("remote")) {

			DesiredCapabilities capabilities = new DesiredCapabilities();

//			Select Operating System:-
			if (ossys.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (ossys.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No Matching Operating System");
				return;
			}

//			Select Operating Browser:
			switch (brname.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;

			default:
				System.out.println("No Matching Browser");
				return;
			}

			dr = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);

		}

		if (propts.getProperty("execution_env").equalsIgnoreCase("local")) {

			switch (brname.toLowerCase()) {
			case "chrome":
				dr = new ChromeDriver();
				break;

			case "edge":
				dr = new EdgeDriver();
				break;

			case "firefox":
				dr = new FirefoxDriver();
				break;

			default:
				System.out.println("invalid Browser Selection...");
				return;
			}
		}

		dr.manage().deleteAllCookies();

		dr.get(propts.getProperty("webUrl")); // reading url from properties file:/

		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass(groups = { "sanity", "regression", "master", "Datadriven" })
	public void teardown() {
		dr.quit();
	}

	public String randomString() {
		String generatstr = RandomStringUtils.randomAlphabetic(5);

		return generatstr;
	}

	public String randomNumber() {
		String generatstr = RandomStringUtils.randomNumeric(10);

		return generatstr;
	}

	public String randomAlphaNumeric() {
		String generatstr = RandomStringUtils.randomAlphabetic(5);
		String genetatnum = RandomStringUtils.randomNumeric(3);

		return (generatstr + "@" + genetatnum);
	}

	public String captureScreen(String tname) {

		String timeStamp = new SimpleDateFormat("").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) dr;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "./screenshorts/" + tname + "_" + timeStamp + ".png";
		File targeFile = new File(targetFilePath);

		sourceFile.renameTo(targeFile);

		return targetFilePath;

	}

}
