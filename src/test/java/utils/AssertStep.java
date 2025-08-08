package utils;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class AssertStep {
	private static final Logger logger = LoggerFactory.getLogger(AssertStep.class);

	private static String captureScreenshotAsBase64(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Screenshot capture failed: {}", e.getMessage());
            return "";
        }
    }

    public static void assertTrue(WebDriver driver, boolean condition, String message) {
        if (condition) {
            logger.info("✅ PASS: {}", message);
            ExtentManager.getTest().log(Status.PASS, message);
        } else {
            logger.error("❎ FAIL: {}", message);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertFalse(WebDriver driver, boolean condition, String message) {
        if (!condition) {
            logger.info("✅ PASS: {}", message);
            ExtentManager.getTest().log(Status.PASS, message);
        } else {
            logger.error("❎ FAIL: {}", message);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertEquals(WebDriver driver, Object actual, Object expected, String message) {
        if (actual.equals(expected)) {
            logger.info("✅ PASS: {} | Actual: {}", message, actual);
            ExtentManager.getTest().log(Status.PASS, "✅ "+message + " | Actual: " + actual);
        } else {
            logger.error("❎ FAIL: {} | Expected: {}, but got: {}", message, expected, actual);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail("❎ "+message + " | Expected: " + expected + ", but got: " + actual,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
         }
    }

    public static void assertNotEquals(WebDriver driver, Object actual, Object expected, String message) {
        if (!actual.equals(expected)) {
            logger.info("✅ PASS: {} | Actual: {}, Expected: {}", message, actual, expected);
            ExtentManager.getTest().log(Status.PASS, message + " | Actual: " + actual + ", Expected: " + expected);
        } else {
            logger.error("❎ FAIL: {} | Both values are equal: {}", message, actual);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message + " | Unexpected match: " + actual,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertNull(WebDriver driver, Object object, String message) {
        if (object == null) {
            logger.info("✅ PASS: {}", message);
            ExtentManager.getTest().log(Status.PASS, message);
        } else {
            logger.error("❎ FAIL: {} | Value is not null: {}", message, object);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message + " | Value is not null: " + object,
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertNotNull(WebDriver driver, Object object, String message) {
        if (object != null) {
            logger.info("✅ PASS: {}", message);
            ExtentManager.getTest().log(Status.PASS, message);
        } else {
            logger.error("❎ FAIL: {} | Value is null", message);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message + " | Value is null",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertContains(WebDriver driver, String actual, String expectedSubstring, String message) {
        if (actual.contains(expectedSubstring)) {
            logger.info("✅ PASS: {} | '{}' contains '{}'", message, actual, expectedSubstring);
            ExtentManager.getTest().log(Status.PASS, message + " | '" + actual + "' contains '" + expectedSubstring + "'");
        } else {
            logger.error("❎ FAIL: {} | '{}' does not contain '{}'", message, actual, expectedSubstring);
            String base64Screenshot = captureScreenshotAsBase64(driver);
            ExtentManager.getTest().fail(message + " | '" + actual + "' does not contain '" + expectedSubstring + "'",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
            Assert.fail(message);
        }
    }

    public static void assertFail(WebDriver driver, String message, Exception e) {
        logger.error("❎ FAIL: {}", message, e);
        String base64Screenshot = captureScreenshotAsBase64(driver);
        ExtentManager.getTest().fail(message,
            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
        Assert.fail(message);
    }

    public static void assertStep(WebDriver driver, String message) {
        logger.info("✅ PASS: {}", message);
        ExtentManager.getTest().log(Status.PASS, message);
    }
}
