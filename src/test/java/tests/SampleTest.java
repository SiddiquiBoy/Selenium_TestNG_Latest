package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.JsonNode;
import base.BaseTest;
import pages.LoginPage;
import utils.ActionUtil;
import utils.AssertStep;
import utils.ExtentManager;
import utils.JsonUtil;

public class SampleTest extends BaseTest {
	
	LoginPage loginPO;
	JsonNode userNode;
	@BeforeMethod(alwaysRun = true)
	public void beforeMethod() throws Exception
	{
		loginPO=new LoginPage(getDriver());
		userNode = JsonUtil.readData("user","loginData.json");
	}
    @Test(priority = 1)
    public void verify_valid_login() {
    	ExtentManager.createTest("valid login","verify user should be able to login with valid username and password", "Mohmad", "Smoke"); 
        
    	ActionUtil.navigateToUrl(getDriver(), "https://practicetestautomation.com/practice-test-login/");
        loginPO.set_username(userNode.path("username").asText());
        loginPO.set_password(userNode.path("password").asText());
        loginPO.click_submit_btn();
        AssertStep.assertEquals(getDriver(), loginPO.get_currentUrl(), "https://practicetestautomation.com/logged-in-successfully/", "verify current url");
    }
    @Test(priority = 2)
    public void verify_invalid_login() {
    	ExtentManager.createTest("invalid login","verify user should be able to login with valid username and password", "Mohmad", "Smoke", "Regression"); 
    	
    	ActionUtil.navigateToUrl(getDriver(), "https://practicetestautomation.com/practice-test-login/");
    	loginPO.set_username(userNode.path("username").asText());
        loginPO.set_password(userNode.path("invalid_password").asText());
        loginPO.click_submit_btn();
        AssertStep.assertEquals(getDriver(), loginPO.get_currentUrl(), "https://practicetestautomation.com/logged-in-successfully/", "verify current url");
    }
}
