package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {
	public SeleniumUtility su = new SeleniumUtility();
	public PropertiesUtility pu = new PropertiesUtility();
	public WebDriver driver;
	public static WebDriver sDriver;// ONLY FOR LISTERNERS

	@BeforeSuite(alwaysRun = true)
	public void createDBConnection() {
		System.out.println("DB connection created");

	}

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void browserLaunch(@Optional("chrome") String BROWSER) throws IOException {

		if (BROWSER.equals("chrome"))
			driver = new ChromeDriver();
		else if (BROWSER.equals("edge")) {

			System.setProperty("WebDriver.edge.driver", ".\\src\\main\\resources\\Drivers\\msedgedriver.exe");
//SessionNotCreatedException,this is relative path

			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox"))
			driver = new FirefoxDriver();
		else
			driver = new ChromeDriver();
		sDriver = driver; // INITIALIZING THE STATIC DRIVER WITH ACTUAL DRIVER
		su.maximizeWindow(driver);
		su.implicitWait(driver, 15);
		String URL = pu.getDataFromProperties("url");
		su.accessApplication(driver, URL);
		System.out.println("Browser launched successfully");
	}

	@BeforeMethod(alwaysRun = true)
	public void loginOperation() throws IOException {
		String UN = pu.getDataFromProperties("username");
		String PWD = pu.getDataFromProperties("password");

		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		System.out.println("login done successfully");

	}

	@AfterMethod(alwaysRun = true)
	public void logoutOperation() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getAccountsIcon();
		hp.signOutOperation(driver);
		System.out.println("logout done successfully");

	}

	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		su.closeBrowser(driver);
	}

	@AfterSuite(alwaysRun = true)
	public void closeDBConnection() {
		System.out.println("DB connection closed");
	}

}