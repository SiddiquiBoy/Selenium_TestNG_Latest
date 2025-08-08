package utils;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;
import java.util.List;

public class ActionUtil {

    private static final Logger logger = LoggerFactory.getLogger(ActionUtil.class);
    private static final int TIMEOUT = 15;

    // ============================= BASIC ELEMENT ACTIONS ============================= //

    public static void click(WebDriver driver, WebElement element, String description) {
        try {
            waitForElementToBeClickable(driver, element);
            element.click();
            logStep("👍 Clicked on: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to click "+description, e);
        }
    }

    public static void sendKeys(WebDriver driver, WebElement element, String value, String description) {
        try {
            waitForElementVisible(driver, element);
            element.clear();
            element.sendKeys(value);
            logStep("👍 Entered '" + value + "' into " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to send keys to: "+description,e);
        }
    }

    public static void clear(WebDriver driver, WebElement element, String description) {
        try {
            waitForElementVisible(driver, element);
            element.clear();
            logStep("👍 Cleared field: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to send keys to: "+description,e);
        }
    }

    public static String getText(WebDriver driver, WebElement element, String description) {
        try {
            waitForElementVisible(driver, element);
            String text = element.getText();
            logStep("👍 Fetched text from " + description + ": " + text);
            return text;
        } catch (Exception e) {
        	AssertStep.assertFail(driver, "Failed to Fetched text from: "+description,e);
            return null;
        }
    }

    public static boolean isDisplayed(WebDriver driver, WebElement element, String description) {
        try {
            waitForElementVisible(driver, element);
            boolean visible = element.isDisplayed();
            logStep(description + " is displayed: " + visible);
            return visible;
        } catch (Exception e) {
        	AssertStep.assertFail(driver, "Element Not visible: "+description,e);
            return false;
        }
    }

    // ============================= DROPDOWN HANDLING ============================= //

    public static void selectByVisibleText(WebDriver driver, WebElement element, String text, String description) {
        try {
            Select dropdown = new Select(element);
            dropdown.selectByVisibleText(text);
            logStep("👍 Selected '" + text + "' from " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to select by text in: "+description,e);
        }
    }

    public static void selectByIndex(WebDriver driver, WebElement element, int index, String description) {
        try {
            Select dropdown = new Select(element);
            dropdown.selectByIndex(index);
            logStep("👍 Selected index " + index + " from " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to select by index in: "+description,e);
        }
    }

    public static void selectByValue(WebDriver driver, WebElement element, String value, String description) {
        try {
            Select dropdown = new Select(element);
            dropdown.selectByValue(value);
            logStep("👍 Selected value '" + value + "' from " + description);
        } catch (Exception e) {
            
        }
    }

    // ============================= WAITS ============================= //
    public static void waitForElementVisible(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementToBeClickable(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void waitForPresenceOfElement(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static void waitForInvisibility(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    public static void waitForPageToLoad(WebDriver driver) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        ExpectedCondition<Boolean> pageLoadCondition = new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState").equals("complete");
            }
        };
        wait.until(pageLoadCondition);
    }

    // ============================= JAVASCRIPT UTILITIES ============================= //

    public static void clickByJS(WebDriver driver, WebElement element, String description) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            logStep("👍 Clicked by JS: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "JS click failed: " + description, e);
        }
    }

    public static void scrollIntoView(WebDriver driver, WebElement element, String description) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            logStep("👍 Scrolled into view: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Scroll into view failed: " + description, e);
        }
    }

    public static void scrollToBottom(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        logStep("👍 Scrolled to bottom of page");
    }

    public static void scrollByPixel(WebDriver driver, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
        logStep("👍 Scrolled by pixels: X=" + x + ", Y=" + y);
    }

    // ============================= ACTIONS ============================= //

    public static void hover(WebDriver driver, WebElement element, String description) {
        try {
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
            logStep("👍 Hovered over: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Hover failed on: " + description, e);
        }
    }

    public static void doubleClick(WebDriver driver, WebElement element, String description) {
        try {
            Actions actions = new Actions(driver);
            actions.doubleClick(element).perform();
            logStep("👍 Double-clicked on: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Double click failed on: " + description, e);
        }
    }

    public static void rightClick(WebDriver driver, WebElement element, String description) {
        try {
            Actions actions = new Actions(driver);
            actions.contextClick(element).perform();
            logStep("👍 Right-clicked on: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Right click failed on: " + description, e);
        }
    }

    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target, String description) {
        try {
            Actions actions = new Actions(driver);
            actions.dragAndDrop(source, target).perform();
            logStep("👍 Dragged and dropped: " + description);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Drag and drop failed: " + description, e);
        }
    }

    // ============================= WINDOW/HANDLING ============================= //

    public static void switchToWindow(WebDriver driver, int windowIndex) {
        try {
            List<String> windows = driver.getWindowHandles().stream().toList();
            driver.switchTo().window(windows.get(windowIndex));
            logStep("👍 Switched to window: " + windowIndex);
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to switch window index: " + windowIndex, e);
        }
    }

    public static void acceptAlert(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
            logStep("👍 Accepted alert");
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to accept alert", e);
        }
    }

    public static void dismissAlert(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            alert.dismiss();
            logStep("👍 Dismissed alert");
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to dismiss alert", e);
        }
    }

    // ============================= LOGGING ============================= //

    private static void logStep(String message) {
        logger.info(message);
        ExtentManager.getTest().log(Status.INFO, message);
    }

//    private static void logError(WebDriver driver, String message, Exception e) {
//        logger.error(message, e);
//        ExtentManager.getTest().log(Status.FAIL, message + " | Exception: " + e.getMessage());
//    }
 // ============================= NAVIGATION METHODS ============================= //

    public static void navigateToUrl(WebDriver driver, String url) {
        try {
            driver.navigate().to(url);
            logStep("👍 Navigated to URL: " + url);
            waitForPageToLoad(driver);
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to navigate to URL: " + url, e);
        }
    }

    public static void openUrl(WebDriver driver, String url) {
        try {
            driver.get(url);
            logStep("👍 Opened URL via get(): " + url);
        } catch (Exception e) {
            AssertStep.assertFail(driver, url+" :Failed to open URL",e);
        }
    }

    public static void refreshPage(WebDriver driver) {
        try {
            driver.navigate().refresh();
            logStep("👍 Refreshed the page");
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to refresh the page", e);
        }
    }

    public static void navigateBack(WebDriver driver) {
        try {
            driver.navigate().back();
            logStep("👍 Navigated back");
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to navigate back", e);
        }
    }

    public static void navigateForward(WebDriver driver) {
        try {
            driver.navigate().forward();
            logStep("👍 Navigated forward");
        } catch (Exception e) {
        	 AssertStep.assertFail(driver, "Failed to navigate forward", e);
        }
    }

    public static String getCurrentUrl(WebDriver driver) {
        try {
            String url = driver.getCurrentUrl();
            logStep("👍 Current URL is: " + url);
            return url;
        } catch (Exception e) {
        	AssertStep.assertFail(driver, "Failed to get Current URL",e);
            return null;
        }
    }

    public static String getPageTitle(WebDriver driver) {
        try {
            String title = driver.getTitle();
            logStep("👍 Page title is: " + title);
            return title;
        } catch (Exception e) {
            AssertStep.assertFail(driver, "Failed to get page title",e);
            return null;
        }
    }
    public static void sleep(long milisec)
    {
    	try {
			Thread.sleep(milisec);
		} catch (Exception e) {
			// TODO: handle exception
		}
    }

}
