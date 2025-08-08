package utils;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static final ExtentReports extentReports = new ExtentReports();
	private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	
    public static String reportLocation="/reports/extent-report_"+getCurrentDateTime()+".html";
	static {
		ExtentSparkReporter reporter = new ExtentSparkReporter(reportLocation);
		try {
			reporter.loadXMLConfig("src/test/java/resources/extent-config.xml");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentReports.attachReporter(reporter);

		extentReports.setSystemInfo("Framework", "Selenium TestNG");
		extentReports.setSystemInfo("Environment", "QA");
		extentReports.setSystemInfo("OS", System.getProperty("os.name"));
	}

	public static ExtentReports getExtentReports() {
		return extentReports;
	}

	public static ExtentTest createTest(String testName, String description, String author, String category) {
		ExtentTest test = extentReports.createTest(testName, description).assignAuthor(author).assignCategory(category);
		extentTest.set(test);
		return test;
	}

	public static ExtentTest createTest(String testName, String description, String author, String category1,
			String category2) {
		ExtentTest test = extentReports.createTest(testName, description).assignAuthor(author).assignCategory(category1)
				.assignCategory(category2);
		extentTest.set(test);
		return test;
	}

	public static ExtentTest getTest() {
		return extentTest.get();
	}

	public static void setTest(ExtentTest test) {
		extentTest.set(test);
	}
	public static String getCurrentDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyy_HH_mm");
        return LocalDateTime.now().format(formatter);
    }
}
