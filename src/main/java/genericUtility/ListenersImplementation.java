package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {
	JavaUtility jutil = new JavaUtility();
	String dateTimeStamp = jutil.getCalenderDeatials("dd-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method started");
		Reporter.log(methodName + "Test method started");
		// Logging every test methods in the Extent Report
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method successfully executed");
		Reporter.log(methodName + "Test method successfully executed");
		// Logging the status as PASS for test method passed
		test.log(Status.PASS, methodName + "Test method successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method failed");
		Reporter.log(methodName + "Test method failed");
		// Logging the status as FAIL for test method failed
		test.log(Status.FAIL, methodName + "Test method failed");
		// Logging the INFO for test method failed about its Thrwoable message
		test.log(Status.INFO, result.getThrowable());
		// TAKING SCREENSHOT
		String screenshotName = methodName + dateTimeStamp;
		SeleniumUtility su = new SeleniumUtility();
		try {
			String path = su.getWebPageScreenshot(BaseClass.sDriver, screenshotName);
			// Attaching screenshot to the report for the failed test method
			test.addScreenCaptureFromPath(path);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method skipped");
		Reporter.log(methodName + "Test method skipped");
		// Logging the status as SKIP for test method skipped
		test.log(Status.SKIP, methodName + "Test method skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method failed bt within success percentage");
		// Reporter.log(methodName+"Test method failed bt within success percentage");
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "Test method failed with timeout");
		// Reporter.log(methodName+"Test method failed with timeout");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test method on start");
		// configuration of Extent report
		ExtentSparkReporter report = new ExtentSparkReporter(".\\Extent Reports\\report-"+dateTimeStamp+".html");
		report.config().setDocumentTitle("QA Report");
		report.config().setReportName("VTiger Report");
		report.config().setTheme(Theme.STANDARD);
		// generate an empty report and add system info
		reports = new ExtentReports();
		reports.attachReporter(report);
		reports.setSystemInfo("Base URL", "http://locakhost:8888");
		reports.setSystemInfo("Base OS", "Windows");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("TestEngineer", "veena");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test method finish");
		// flushing the generated report
		reports.flush();
	}
}