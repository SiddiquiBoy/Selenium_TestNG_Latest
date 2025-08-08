package base;


import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.testng.listener.ExtentITestListenerClassAdapter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import utils.ExtentManager;

@Listeners({ExtentITestListenerClassAdapter.class})
public class BaseTest {
	
    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @BeforeMethod (alwaysRun = true)
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver.set(new ChromeDriver());
        getDriver().manage().window().maximize();
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown() {
    	if(getDriver()!=null) {
        getDriver().quit();
    	}
        ExtentManager.getExtentReports().flush();
    }

    public WebDriver getDriver() {
        return driver.get();
    }

    public ExtentTest getTest() {
        return extentTest.get();
    }
    @AfterSuite(alwaysRun = true)
    public void get_report()
    {
    	System.out.println("================================================================");
    	System.out.println("Please find your report: "+System.getProperty("user.dir")+ExtentManager.reportLocation);
    	System.out.println("================================================================");
    }
}
