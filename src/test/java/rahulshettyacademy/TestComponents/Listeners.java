package rahulshettyacademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import rahulshettyacademy.reasources.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener {
	ExtentReports reports=ExtentReportNG.getReporterObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> tl=new ThreadLocal<ExtentTest>();//thread safe
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started: " + result.getName());
		test=reports.createTest(result.getMethod().getMethodName());
		tl.set(test);//unique thread id(error validation test)-->test
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: " + result.getName());
		test.log(Status.PASS,"Test is passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed: " + result.getName());
		//test.log(Status.FAIL,"Test is Failed");
		tl.get().fail(result.getThrowable());//
		try {
			driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		try {
			String filepath = getScreenshot(result.getMethod().getMethodName(),driver);
			tl.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped: " + result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("Partial Failure: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Execution Started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Execution Finished: " + context.getName());
		reports.flush();
	}

}
