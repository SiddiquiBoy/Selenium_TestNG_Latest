package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionUtil;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initializes all @FindBy
    }
    // Locators
    @FindBy(xpath = "//input[@id='username']")
    private WebElement username_fld ;
    @FindBy(xpath = "//input[@id='password']")
    private WebElement password_fld ;
    @FindBy(xpath = "//button[@id='submit']")
    private WebElement submit_btn ;

    // Actions
    public void set_username(String username) {
        ActionUtil.sendKeys(driver, username_fld, username, "username field");
    }
    
    public String get_title()
    {
    	return ActionUtil.getPageTitle(driver);
    }
    public void set_password(String password)
    {
    	ActionUtil.sendKeys(driver, password_fld, password, "password field");
    }
    public void click_submit_btn()
    {
    	ActionUtil.click(driver, submit_btn, "submit button");
    	ActionUtil.sleep(4000);
    }
    public String get_currentUrl()
    {
    	return ActionUtil.getCurrentUrl(driver);
    }
    
    
}
